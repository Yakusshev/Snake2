package com.example.domain.gamestate;

public abstract class GameState {
    private GameState() {}

    public static final class Pause extends GameState {
        public static final Pause INSTANCE = new Pause();
        private Pause() {}
    }

    public static final class Play extends GameState {
        public static final Play INSTANCE = new Play();
        private Play() {}
    }

    public static final class GameOver extends GameState {
        public static final GameOver INSTANCE = new GameOver();
        private GameOver() {}
    }
}
