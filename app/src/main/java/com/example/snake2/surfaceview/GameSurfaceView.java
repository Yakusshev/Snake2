package com.example.snake2.surfaceview;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.SurfaceView;

import com.example.domain.models.Apple;
import com.example.domain.models.Field;
import com.example.domain.models.Snake;
import com.example.snake2.R;
import com.example.snake2.activity.ViewModelObserver;

import static com.example.domain.config.ConfigKt.GLOW;

public class GameSurfaceView extends SurfaceView implements ViewModelObserver {

    private final int backgroundColor;

    private final Paint paintSnake = new Paint();
    private final Paint paintSnakeBlur = new Paint();

    private final Paint paintApple = new Paint();
    private final Paint paintAppleBlur = new Paint();

    public final Path path = new Path();

    public GameSurfaceView(Context context, AttributeSet attrs) {
        super(context, attrs);

        backgroundColor = context.getColor(R.color.background_surface_view);
        int snakeColor = context.getColor(R.color.snake);
        int appleColor = context.getColor(R.color.apple);

        paintSnake.setStyle(Paint.Style.FILL);
        paintSnake.setColor(snakeColor);

        paintSnakeBlur.set(paintSnake);
        paintSnakeBlur.setMaskFilter(new BlurMaskFilter(30f, BlurMaskFilter.Blur.SOLID));

        paintApple.set(paintSnake);
        paintApple.setColor(appleColor);

        paintAppleBlur.set(paintSnakeBlur);
        paintAppleBlur.setColor(appleColor);
    }

    @Override
    public void draw(Field gameModel) {
        drawFrameRect(gameModel);
    }

    public void drawFrameRect(Field gameModel) {
        Canvas canvas = null;
        try {
            canvas = getHolder().lockCanvas();
            if (canvas != null) {
                if (GLOW) {
                    drawFrameGlowPath(canvas, gameModel);
                } else {
                    drawFrameRect(canvas, gameModel);
                }
            }
        } catch (NullPointerException e) {
            e.printStackTrace();
        } finally {
            if (canvas != null) {
                getHolder().unlockCanvasAndPost(canvas);
            }
        }
    }

    private void drawFrameRect(Canvas canvas, Field gameModel) {
        canvas.drawColor(backgroundColor);

        for (Apple apple : gameModel.getApples()) {
            canvas.drawRect(apple.getRect(), paintApple);
        }

        for (Snake s : gameModel.getSnake()) {
            canvas.drawRect(s.getRect(), paintSnake);
        }
    }

    private void drawFrameGlowPath(Canvas canvas, Field gameModel) {
        canvas.drawColor(backgroundColor);

        for (Apple apple : gameModel.getApples()) {
            for (int i = 0; i < 4; i++) {
                canvas.drawRect(apple.getRect(), paintAppleBlur);
            }
        }

        path.reset();
        for (Snake s : gameModel.getSnake()) {
            path.addRect(new RectF(s.getRect()), Path.Direction.CW);
        }
        canvas.drawPath(path, paintSnakeBlur);
    }
}
