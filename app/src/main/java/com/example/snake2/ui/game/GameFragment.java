package com.example.snake2.ui.game;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.HapticFeedbackConstants;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;

import com.example.domain.config.Direction;
import com.example.domain.gamestate.GameStateController;
import com.example.domain.gamestate.GameStateControllerObserver;
import com.example.snake2.R;
import com.example.snake2.activity.GameViewModel;
import com.example.snake2.databinding.FragmentGameBinding;

public class GameFragment extends Fragment implements GameStateControllerObserver {

    private FragmentGameBinding binding;
    private GameViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {
        binding = FragmentGameBinding.inflate(inflater, container, false);
        Log.d("threads", "MainLooper: " + Looper.getMainLooper());
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        Log.d("threads", "onViewCreated: " + Looper.myLooper());

        viewModel = new ViewModelProvider(requireActivity()).get(GameViewModel.class);
        GameStateController.getInstance().setObserver(this);

        viewModel.getCounterLiveData().observe(getViewLifecycleOwner(), counter -> {
            binding.appleCounter.setText(String.valueOf(counter.getApples()));
            binding.liveCounter.setText(String.valueOf((int) counter.getLives()));
        });

        setButtonsListeners();
    }

    @SuppressLint("ClickableViewAccessibility")
    private void setButtonsListeners() {
        setDirectionButtonOnTouchListener(binding.topButton, Direction.Top);
        setDirectionButtonOnTouchListener(binding.rightButton, Direction.Right);
        setDirectionButtonOnTouchListener(binding.bottomButton, Direction.Bottom);
        setDirectionButtonOnTouchListener(binding.leftButton, Direction.Left);

        binding.pause.setOnClickListener(v -> {
            GameStateController.getInstance().pauseGame();
            controlButtonClick(v);
        });
    }

    @SuppressLint("ClickableViewAccessibility")
    private void setDirectionButtonOnTouchListener(View button, Direction direction) {
        button.setOnTouchListener((view, event) -> {
            switch (event.getAction()) {
                case MotionEvent.ACTION_DOWN:
                    viewModel.changeDirection(direction);
                    view.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                    view.startAnimation(AnimationUtils.loadAnimation(getContext(), android.R.anim.fade_in));
                    return true;
                case MotionEvent.ACTION_UP:
                    view.performClick();
                    return true;
            }
            return false;
        });
    }

    private void controlButtonClick(View v) {
        v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
        v.startAnimation(AnimationUtils.loadAnimation(v.getContext(), android.R.anim.fade_out));
    }

    @Override
    public void pauseGame() {
        if (getActivity() == null) return;
        getActivity().runOnUiThread(() -> {
            NavController navController = NavHostFragment.findNavController(this);
            if (navController.getCurrentDestination() != null && navController.getCurrentDestination().getId() == R.id.GameFragment) {
                navController.navigate(R.id.action_GameFragment_to_MainMenuFragment);
            }
        });
    }

    @Override
    public void gameOver() {
        if (getActivity() == null) return;
        getActivity().runOnUiThread(() -> NavHostFragment.findNavController(this).navigate(R.id.action_GameFragment_to_GameOverFragment));
    }

    @Override
    public void resumeGame() {}

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        GameStateController.getInstance().setObserver(null);
        binding = null;
    }

    @Override
    public void onPause() {
        GameStateController.getInstance().pauseGame();
        super.onPause();
    }

    @Override
    public void onResume() {
        super.onResume();
        GameStateController.getInstance().resumeGame();
    }
}
