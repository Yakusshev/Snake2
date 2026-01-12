package com.example.snake2.threads;

import android.os.SystemClock;

public abstract class AbstractThread extends Thread {
    protected final int maxFrameSkip = 5;
    private int ticksPerSecond = TICKS_60;
    protected int skipTicks = 1000 / ticksPerSecond;

    public static final int TICKS_10 = 10;
    public static final int TICKS_30 = 30;
    public static final int TICKS_60 = 60;
    public static final int TICKS_120 = 120;

    public AbstractThread(String name) {
        super(name);
    }

    protected long getTickCount() {
        return SystemClock.uptimeMillis();
    }

    public void changeTicks() {
        if (ticksPerSecond == TICKS_60) {
            ticksPerSecond = TICKS_10;
        } else {
            ticksPerSecond = TICKS_60;
        }
        skipTicks = 1000 / ticksPerSecond;
    }

    public int getMaxFrameSkip() {
        return maxFrameSkip;
    }

    public int getSkipTicks() {
        return skipTicks;
    }
}
