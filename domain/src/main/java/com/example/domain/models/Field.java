package com.example.domain.models;

import android.graphics.Rect;

import com.example.domain.config.Direction;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import static com.example.domain.config.ConfigKt.APPLE_SIZE_DEFAULT;
import static com.example.domain.config.ConfigKt.DEFAULT_DIRECTION;
import static com.example.domain.config.ConfigKt.SNAKE_SIZE_DEFAULT;
import static com.example.domain.config.ConfigKt.START_APPLES_SIZE_DEFAULT;
import static com.example.domain.config.ConfigKt.START_SNAKE_LENGTH;

public class Field {
    private final ArrayList<Snake> _snake = new ArrayList<>();
    private final ArrayList<Apple> _apples = new ArrayList<>();
    private final Counter _counter = new Counter();

    private Integer width;
    private Integer height;

    private boolean isModelInitialized = false;

    public List<Snake> getSnake() {
        return Collections.unmodifiableList(_snake);
    }

    public List<Apple> getApples() {
        return Collections.unmodifiableList(_apples);
    }

    public Counter getCounter() {
        return _counter;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void setDimensions(int width, int height) {
        this.width = width;
        this.height = height;
        if (!isModelInitialized) {
            initialize();
        }
    }

    private void initialize() {
        int startLeft = width / 2;
        int startTop = height / 2 + SNAKE_SIZE_DEFAULT * 10;

        _snake.add(
                new Snake(
                        new Rect(startLeft, startTop, startLeft + SNAKE_SIZE_DEFAULT, startTop + SNAKE_SIZE_DEFAULT),
                        DEFAULT_DIRECTION,
                        0
                )
        );
        for (int i = 0; i < START_SNAKE_LENGTH - 1; i++) {
            growSnake();
        }
        for (int i = 0; i < START_APPLES_SIZE_DEFAULT; i++) {
            addApple();
        }
        isModelInitialized = true;
    }

    public void restartGame() {
        _snake.clear();
        _apples.clear();
        _counter.restartGame();
        initialize();
    }

    private void growSnake() {
        Rect rectangle;
        Snake lastSnake = _snake.get(_snake.size() - 1);
        Rect lastSnakeRect = lastSnake.getRect();
        Direction direction = lastSnake.getDirection();

        if (direction == Direction.Top) {
            rectangle = new Rect(
                    lastSnakeRect.left,
                    lastSnakeRect.bottom,
                    lastSnakeRect.right,
                    lastSnakeRect.bottom + SNAKE_SIZE_DEFAULT
            );
        } else if (direction == Direction.Right) {
            rectangle = new Rect(
                    lastSnakeRect.left - SNAKE_SIZE_DEFAULT,
                    lastSnakeRect.top,
                    lastSnakeRect.left,
                    lastSnakeRect.bottom
            );
        } else if (direction == Direction.Bottom) {
            rectangle = new Rect(
                    lastSnakeRect.left,
                    lastSnakeRect.top - SNAKE_SIZE_DEFAULT,
                    lastSnakeRect.right,
                    lastSnakeRect.top
            );
        } else { // Left
            rectangle = new Rect(
                    lastSnakeRect.right,
                    lastSnakeRect.top,
                    lastSnakeRect.right + SNAKE_SIZE_DEFAULT,
                    lastSnakeRect.bottom
            );
        }
        _snake.add(new Snake(rectangle, direction, _snake.size()));
    }

    public void addApple() {
        Random random = new Random();
        int x;
        int y;

        while (true) {
            x = random.nextInt(width - APPLE_SIZE_DEFAULT);
            y = random.nextInt(height - APPLE_SIZE_DEFAULT);
            // The collision check was commented out in the original file, so I'm respecting that.
            break;
        }

        _apples.add(new Apple(new Rect(x, y, x + APPLE_SIZE_DEFAULT, y + APPLE_SIZE_DEFAULT)));
    }

    public void appleEaten(Apple apple) {
        _apples.remove(apple);
        growSnake();
        if (_apples.size() <= 1) {
            for (int i = 0; i < START_APPLES_SIZE_DEFAULT; i++) {
                addApple();
            }
        }
        _counter.appleEaten();
    }

    public boolean snakeEaten(int s) {
        for (int i = _snake.size() - 1; i >= s; i--) {
            _snake.remove(i);
            _counter.snakeEaten();
        }
        return _counter.isDead();
    }
}
