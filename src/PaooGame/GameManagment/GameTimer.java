package PaooGame.GameManagment;

public class GameTimer {
    private long startTime;
    private long endTime;
    private long pausedTime;
    private boolean isRunning;
    private boolean isPaused;

    public GameTimer() {
        reset();
    }

    public void start() {
        if (!isRunning) {
            startTime = System.currentTimeMillis() - pausedTime;
            isRunning = true;
            isPaused = false;
            pausedTime = 0;
        }
    }

    public void resume() {
        if (isRunning && isPaused) {
            startTime = System.currentTimeMillis() - pausedTime;
            isPaused = false;
            pausedTime = 0;
        }
    }

    public void stop() {
        if (isRunning) {
            endTime = System.currentTimeMillis();
            isRunning = false;
        }
    }

    public void pause() {
        if (isRunning && !isPaused) {
            pausedTime = System.currentTimeMillis() - startTime;
            isPaused = true;
        }
    }

    public void reset() {
        startTime = 0;
        endTime = 0;
        pausedTime = 0;
        isRunning = false;
        isPaused = false;
    }

    public long getTime() {
        if (isPaused) {
            return pausedTime;
        } else if (isRunning) {
            return System.currentTimeMillis() - startTime;
        } else {
            return endTime - startTime;
        }
    }

    public String getFormattedTime() {
        long time = getTime() / 1000;
        long minutes = time / 60;
        long seconds = time % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }

    public void setTime(long timeMillis) {
        this.startTime = System.currentTimeMillis() - timeMillis;
    }
}