package com.example.snake2.threads;

import com.example.domain.config.ConfigKt;
import com.example.domain.gamestate.GameState;
import com.example.domain.gamestate.GameStateController;
import com.example.snake2.activity.GameViewModel;

public class GameThread extends AbstractThread {

    private final GameViewModel viewModel;

    public GameThread(GameViewModel viewModel, String name) {
        super(name);
        this.viewModel = viewModel;
    }

    @Override
    public void run() {
        long counter = 0;
        long nextGameTick = getTickCount();

        while (viewModel.isRunning()) {
            int loops = 0;

            while (getTickCount() > nextGameTick && loops < getMaxFrameSkip()) {
                boolean timeToAddApple = (double) counter / 300000000 > ConfigKt.ADD_APPLE_PERIOD_DEFAULT;
                if (timeToAddApple) {
                    counter = 0;
                }

                viewModel.updateGame(timeToAddApple);
                nextGameTick += getSkipTicks();

                loops++;
            }

            while (!(GameStateController.getInstance().getGameState() instanceof GameState.Play)) {
                try {
                    sleep(getSkipTicks());
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                nextGameTick = getTickCount();
                loops++;
            }
            counter += getSkipTicks();
        }
    }
}
