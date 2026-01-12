package com.example.snake2.threads;

import com.example.snake2.activity.GameViewModel;

public class DrawingThread extends AbstractThread {

    private final GameViewModel viewModel;

    public DrawingThread(GameViewModel viewModel, String name) {
        super(name);
        this.viewModel = viewModel;
    }

    @Override
    public void run() {
        long nextGameTick = getTickCount();
        while (viewModel.isRunning()) {
            int loops = 0;
            while (getTickCount() > nextGameTick && loops < getMaxFrameSkip()) {
                viewModel.drawFrame();
                nextGameTick += getSkipTicks();
                loops++;
            }
        }
    }
}
