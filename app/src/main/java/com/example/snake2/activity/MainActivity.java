package com.example.snake2.activity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.preference.PreferenceManager;

import com.example.domain.config.ConfigKt;
import com.example.snake2.R;
import com.example.snake2.databinding.ActivityMainBinding;
import com.example.snake2.surfaceview.SurfaceHolderCallback;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    private GameViewModel viewModel;
    private SurfaceHolderCallback surfaceHolderCallback;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        super.onCreate(savedInstanceState);
        Log.d("threads", "onCreate(): " + Thread.currentThread());

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this).get(GameViewModel.class);

        hideSystemBars();
        setPreferences();
    }

    @Override
    protected void onStart() {
        super.onStart();
        surfaceHolderCallback = new SurfaceHolderCallback(viewModel, binding.surfaceView, this);
        binding.surfaceView.getHolder().addCallback(surfaceHolderCallback);
        viewModel.registerViewModelObserver(binding.surfaceView);
    }

    @Override
    protected void onStop() {
        viewModel.unregisterViewModelObserver();
        if (surfaceHolderCallback != null) {
            binding.surfaceView.getHolder().removeCallback(surfaceHolderCallback);
            surfaceHolderCallback = null;
        }
        super.onStop();
    }

    private void setPreferences() {
        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(this);
        ConfigKt.GLOW = prefs.getBoolean(getString(R.string.glow_key), ConfigKt.GLOW_DEFAULT);
        try {
            ConfigKt.START_SNAKE_LENGTH = prefs.getInt(getString(R.string.snake_length_key), ConfigKt.START_SNAKE_LENGTH_DEFAULT);
        } catch (Exception e) {
            // In case the stored preference is not an int
            ConfigKt.START_SNAKE_LENGTH = ConfigKt.START_SNAKE_LENGTH_DEFAULT;
        }
    }

    private void hideSystemBars() {
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        insetsController.setSystemBarsBehavior(WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);
        insetsController.hide(WindowInsetsCompat.Type.systemBars());
    }

    @Override
    public boolean onSupportNavigateUp() {
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        return navController.navigateUp() || super.onSupportNavigateUp();
    }

    @Override
    protected void onDestroy() {
        binding = null;
        super.onDestroy();
    }
}
