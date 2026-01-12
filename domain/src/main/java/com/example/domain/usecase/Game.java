package com.example.domain.usecase;

import com.example.domain.config.Direction;
import com.example.domain.gamestate.GameStateController;
import com.example.domain.models.Apple;
import com.example.domain.models.Field;
import com.example.domain.models.Snake;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static com.example.domain.config.ConfigKt.SNAKE_SIZE_DEFAULT;
import static com.example.domain.config.ConfigKt.SNAKE_STEP_DEFAULT;

public class Game {
    private final Field model = new Field();
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    public Field getModel() {
        return model;
    }

    public Field setDimensions(int width, int height) {
        model.setDimensions(width, height);
        return model;
    }

    public void updateGame(boolean timeToAddApples) {
        if (timeToAddApples) {
            model.addApple();
        }
        for (int i = 0; i < model.getSnake().size(); i++) {
            moveSnake(model.getSnake().get(i), i);
        }
        checkSnakeCollision();
        checkAppleCollision();
    }

    private void gameOver() {
        GameStateController.getInstance().gameOver();
    }

    public void restartGame() {
        model.restartGame();
        GameStateController.getInstance().resumeGame();
    }

    private void moveSnake(Snake snake, int index) {
        boolean last = index == model.getSnake().size() - 1;
        switch (snake.getDirection()) {
            case Top:
                snake.moveTop(last, model.getHeight());
                break;
            case Right:
                snake.moveRight(last, model.getWidth());
                break;
            case Bottom:
                snake.moveBottom(last, model.getHeight());
                break;
            case Left:
                snake.moveLeft(last, model.getWidth());
                break;
        }
        if (snake.isTurning()) {
            snake.setTurningProgress(snake.getTurningProgress() + SNAKE_STEP_DEFAULT);

            if (snake.getTurningProgress() >= SNAKE_SIZE_DEFAULT + SNAKE_STEP_DEFAULT) {
                snake.onChangedDirection();
                if (index < model.getSnake().size() - 1) {
                    model.getSnake().get(index + 1).changeDirection(snake.getDirection());
                }
            }
        }
    }

    private void checkAppleCollision() {
        if (model.getSnake().isEmpty()) return;
        android.graphics.Rect headRect = model.getSnake().get(0).getRect();
        for (Apple apple : model.getApples()) {
            if (android.graphics.Rect.intersects(apple.getRect(), headRect)) {
                model.appleEaten(apple);
                break;
            }
        }
    }

    private void checkSnakeCollision() {
        if (model.getSnake().size() < 5) return;

        Integer eatenRect = null;
        android.graphics.Rect headRect = model.getSnake().get(0).getRect();

        for (int i = 4; i < model.getSnake().size(); i++) {
            Snake s = model.getSnake().get(i);

            if (android.graphics.Rect.intersects(s.getRect(), headRect)) {
                eatenRect = i;
                break;
            }
        }
        if (eatenRect != null) {
            if (model.snakeEaten(eatenRect)) {
                gameOver();
            }
        }
    }

    public void changeDirection(Direction dir) {
        if (model.getSnake().isEmpty()) return;

        executor.execute(() -> {
            Snake head = model.getSnake().get(0);
            Direction currentDirection = head.getDirection();
            if (currentDirection == dir) {
                return;
            }
            switch (currentDirection) {
                case Top:
                    if (dir == Direction.Bottom) return;
                    break;
                case Right:
                    if (dir == Direction.Left) return;
                    break;
                case Bottom:
                    if (dir == Direction.Top) return;
                    break;
                case Left:
                    if (dir == Direction.Right) return;
                    break;
            }
            while (head.isTurning() || head.isTransition()) {
                try {
                    Thread.sleep(1);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            head.changeDirection(dir);
        });
    }
}
