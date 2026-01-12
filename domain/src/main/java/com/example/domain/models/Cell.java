package com.example.domain.models;

import android.graphics.Rect;

public abstract class Cell {
    private final Rect rect;

    public Cell(Rect rect) {
        this.rect = rect;
    }

    public Rect getRect() {
        return rect;
    }
}
