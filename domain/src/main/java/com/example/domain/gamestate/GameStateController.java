package com.example.domain.gamestate;

public class GameStateController {
    private static final GameStateController INSTANCE = new GameStateController();

    private GameState state = GameState.Pause.INSTANCE;
    private GameStateControllerObserver observer;

    private GameStateController() {}

    public static GameStateController getInstance() {
        return INSTANCE;
    }

    public GameState getGameState() {
        return state;
    }

    public void setObserver(GameStateControllerObserver observer) {
        this.observer = observer;
    }

    public void resumeGame() {
        state = GameState.Play.INSTANCE;
        if (observer != null) {
            observer.resumeGame();
        }
    }

    public void pauseGame() {
        state = GameState.Pause.INSTANCE;
        if (observer != null) {
            observer.pauseGame();
        }
    }

    public void gameOver() {
        state = GameState.GameOver.INSTANCE;
        if (observer != null) {
            observer.gameOver();
        }
    }
}
