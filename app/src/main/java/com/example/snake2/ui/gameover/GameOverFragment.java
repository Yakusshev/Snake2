package com.example.snake2.ui.gameover;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.fragment.NavHostFragment;

import com.example.snake2.R;
import com.example.snake2.activity.GameViewModel;
import com.example.snake2.databinding.FragmentGameOverBinding;

public class GameOverFragment extends Fragment {

    private FragmentGameOverBinding binding;
    private GameViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentGameOverBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(requireActivity()).get(GameViewModel.class);

        binding.restartGame.setOnClickListener(v -> {
            viewModel.restartGame();
            NavHostFragment.findNavController(this).navigate(R.id.action_GameOverFragment_to_GameFragment);
        });

        binding.buttonSettings.setOnClickListener(v -> {
            NavHostFragment.findNavController(this).navigate(R.id.action_GameOverFragment_to_PreferenceContainerFragment);
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
