package Model;

import se.mau.DA343A.VT26.assignment2.IPauseButtonPressedCallback;

public class PauseButtonHandler implements IPauseButtonPressedCallback {
    PauseState pauseState;

    public PauseButtonHandler(PauseState pauseState) {
        this.pauseState = pauseState;
    }

    @Override
    public void playPauseButtonPressed() {
        pauseState.toggleState();
    }
}
