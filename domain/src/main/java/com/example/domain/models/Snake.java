package com.example.domain.models;

import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;

import com.example.domain.config.Direction;
import static com.example.domain.config.ConfigKt.SNAKE_SIZE_DEFAULT;
import static com.example.domain.config.ConfigKt.SNAKE_STEP_DEFAULT;

import org.jetbrains.annotations.TestOnly;

import java.util.Objects;

public class Snake extends Cell {
    private Direction direction;
    private final int index;

    private boolean transition = false;
    private boolean turning = false;
    private int turningProgress = SNAKE_SIZE_DEFAULT + SNAKE_STEP_DEFAULT;
    private final Paint paint = new Paint();

    public Snake(Rect rect, Direction direction, int index) {
        super(rect);
        this.direction = direction;
        this.index = index;

        switch (index % 2) {
            case 0:
                setColor(Color.GREEN);
                break;
            case 1:
                setColor(Color.CYAN);
                break;
            case 2:
                setColor(Color.BLUE);
                break;
        }
    }

    @TestOnly
    private void setColor(int color) {
        paint.setColor(color);
    }

    public void moveTop(boolean last, int height) {
        Rect rect = getRect();
        if (rect.bottom >= 0) {
            rect.top -= SNAKE_STEP_DEFAULT;
            if (!turning || last) rect.bottom -= SNAKE_STEP_DEFAULT;
            if (isTransition() && rect.bottom <= height) completeTransition();
        } else {
            rect.top = height;
            rect.bottom = height + SNAKE_SIZE_DEFAULT;
        }
        if (rect.top <= 5) startTransition();
    }

    public void moveRight(boolean last, int width) {
        Rect rect = getRect();
        if (rect.left <= width) {
            rect.right += SNAKE_STEP_DEFAULT;
            if (!turning || last) rect.left += SNAKE_STEP_DEFAULT;
            if (isTransition() && rect.left >= 0) completeTransition();
        } else {
            startTransition();
            rect.left = 0 - SNAKE_SIZE_DEFAULT;
            rect.right = 0;
        }
        if (rect.right >= width - 5) startTransition();
    }

    public void moveBottom(boolean last, int height) {
        Rect rect = getRect();
        if (rect.top <= height) {
            rect.bottom += SNAKE_STEP_DEFAULT;
            if (!turning || last) rect.top += SNAKE_STEP_DEFAULT;
            if (isTransition() && rect.top >= 0) completeTransition();
        } else {
            rect.top = 0 - SNAKE_SIZE_DEFAULT;
            rect.bottom = 0;
        }
        if (rect.bottom >= height - 5) startTransition();
    }

    public void moveLeft(boolean last, int width) {
        Rect rect = getRect();
        if (rect.right >= 0) {
            rect.left -= SNAKE_STEP_DEFAULT;
            if (!turning || last) rect.right -= SNAKE_STEP_DEFAULT;
            if (isTransition() && rect.right <= width) completeTransition();
        } else {
            rect.left = width;
            rect.right = width + SNAKE_SIZE_DEFAULT;
        }
        if (rect.left <= 5) startTransition();
    }

    public void changeDirection(Direction direction) {
        this.direction = direction;
        turning = true;
        turningProgress = 0;
    }

    public void onChangedDirection() {
        turning = false;
        Rect rect = getRect();
        switch (direction) {
            case Top:
                rect.bottom = rect.top + SNAKE_SIZE_DEFAULT;
                break;
            case Right:
                rect.left = rect.right - SNAKE_SIZE_DEFAULT;
                break;
            case Bottom:
                rect.top = rect.bottom - SNAKE_SIZE_DEFAULT;
                break;
            case Left:
                rect.right = rect.left + SNAKE_SIZE_DEFAULT;
                break;
        }
    }

    private void startTransition() {
        transition = true;
    }

    private void completeTransition() {
        transition = false;
    }

    public boolean isTransition() {
        return transition;
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public int getIndex() {
        return index;
    }

    public boolean isTurning() {
        return turning;
    }

    public void setTurning(boolean turning) {
        this.turning = turning;
    }

    public int getTurningProgress() {
        return turningProgress;
    }

    public void setTurningProgress(int turningProgress) {
        this.turningProgress = turningProgress;
    }

    public Paint getPaint() {
        return paint;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Snake snake = (Snake) o;
        return index == snake.index && getRect().equals(snake.getRect()) && direction == snake.direction;
    }

    @Override
    public int hashCode() {
        return Objects.hash(getRect(), direction, index);
    }

    @Override
    public String toString() {
        return "Snake{" +
                "rect=" + getRect() +
                ", direction=" + direction +
                ", index=" + index +
                '}';
    }
}
