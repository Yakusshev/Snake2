package com.example.domain.gamestate;

public interface GameStateControllerObserver {
    void resumeGame();
    void pauseGame();
    void gameOver();
}
