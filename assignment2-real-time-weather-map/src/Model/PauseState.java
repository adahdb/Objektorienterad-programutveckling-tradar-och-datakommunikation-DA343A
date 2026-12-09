package Model;

public class PauseState {
    boolean isPaused;

    public synchronized boolean getPausedStatus() {
        return isPaused;
    }

    public synchronized void toggleState() {
        if (isPaused) {
            isPaused = false;
        } else {
            isPaused = true;
        }
    }
}
