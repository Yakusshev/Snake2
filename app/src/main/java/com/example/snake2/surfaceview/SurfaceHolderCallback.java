package com.example.snake2.surfaceview;

import android.view.SurfaceHolder;

import com.example.snake2.activity.GameViewModel;
import com.example.snake2.activity.MainActivity;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class SurfaceHolderCallback implements SurfaceHolder.Callback {

    private final GameViewModel viewModel;
    private final GameSurfaceView surfaceView;
    private final MainActivity activity;
    private final Executor executor = Executors.newSingleThreadExecutor();


    public SurfaceHolderCallback(GameViewModel viewModel, GameSurfaceView surfaceView, MainActivity activity) {
        this.viewModel = viewModel;
        this.surfaceView = surfaceView;
        this.activity = activity;
    }

    @Override
    public void surfaceCreated(SurfaceHolder holder) {
        viewModel.setDimensions(surfaceView.getWidth(), surfaceView.getHeight());

        viewModel.getLiveData().observe(activity, field -> {
            executor.execute(() -> {
                surfaceView.drawFrameRect(field);
            });
        });

        viewModel.startThreads();
    }

    @Override
    public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
        viewModel.setDimensions(surfaceView.getWidth(), surfaceView.getHeight());
    }

    @Override
    public void surfaceDestroyed(SurfaceHolder holder) {
        // viewModel.joinThreads() and viewModel.unregisterViewModelObserver() were commented out in the original file
    }
}
