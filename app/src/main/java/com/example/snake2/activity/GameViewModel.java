package com.example.snake2.activity;

import androidx.annotation.MainThread;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.domain.config.Direction;
import com.example.domain.models.Counter;
import com.example.domain.usecase.Game;
import com.example.domain.models.Field;
import com.example.snake2.threads.DrawingThread;
import com.example.snake2.threads.GameThread;

public class GameViewModel extends ViewModel {
    private final MutableLiveData<Field> _liveData = new MutableLiveData<>();
    public LiveData<Field> getLiveData() {
        return _liveData;
    }

    private final MutableLiveData<Counter> _counterLiveData = new MutableLiveData<>();
    public LiveData<Counter> getCounterLiveData() {
        return _counterLiveData;
    }

    private final Game game = new Game();

    private final GameThread gameThread = new GameThread(this, "GameThread");
    private final DrawingThread drawingThread = new DrawingThread(this, "DrawingThread");
    private boolean running = false;

    private ViewModelObserver viewModelObserver;

    public void startThreads() {
        if (!running) {
            running = true;
            gameThread.start();
            drawingThread.start();
        }
    }

    public boolean isRunning() {
        return running;
    }

    public void registerViewModelObserver(ViewModelObserver observer) {
        viewModelObserver = observer;
    }

    public void unregisterViewModelObserver() {
        viewModelObserver = null;
    }

    @MainThread
    public void setDimensions(int width, int height) {
        _liveData.setValue(game.setDimensions(width, height));
    }

    public void changeDirection(Direction direction) {
        game.changeDirection(direction);
    }

    public void drawFrame() {
        if (viewModelObserver != null) {
            viewModelObserver.draw(game.getModel());
        }
        _counterLiveData.postValue(game.getModel().getCounter());
    }

    public void updateGame(boolean timeToAddApples) {
        game.updateGame(timeToAddApples);
    }

    public void restartGame() {
        game.restartGame();
    }
}
