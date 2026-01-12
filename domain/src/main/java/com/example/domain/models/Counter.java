package com.example.domain.models;

public class Counter {
    private int apples = 0;
    private float lives = 1f;

    public int getApples() {
        return apples;
    }

    public float getLives() {
        return lives;
    }

    public void restartGame() {
        apples = 0;
        lives = 1f;
    }

    public void appleEaten() {
        apples++;
        lives += 0.25f;
    }

    public void snakeEaten() {
        lives--;
    }

    public boolean isDead() {
        return lives < 0;
    }
}
