package com.example.domain.models;

import android.graphics.Rect;

import java.util.Objects;

public class Apple extends Cell {

    public Apple(Rect rect) {
        super(rect);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Apple apple = (Apple) o;
        return Objects.equals(getRect(), apple.getRect());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getRect());
    }

    @Override
    public String toString() {
        return "Apple{" +
                "rect=" + getRect() +
                '}';
    }
}
