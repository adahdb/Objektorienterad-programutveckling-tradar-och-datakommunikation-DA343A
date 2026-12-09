package View;
import Controller.Controller;
import se.mau.DA343A.VT26.assignment2.*;
import se.mau.DA343A.VT26.assignment2.IPauseButtonPressedCallback;

import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

public class AppGUI extends GUI {
    private List <IPauseButtonPressedCallback> callbacks = new ArrayList<>();
    Controller controller;


    public AppGUI(BufferedImage mapImage, Controller controller) {
        super(mapImage);
        this.controller = controller;
    }

    @Override
    public synchronized  void addPlayPauseButtonCallback(IPauseButtonPressedCallback iPauseButtonPressedCallback) {
        callbacks.add(iPauseButtonPressedCallback);
    }

    @Override
    public synchronized  void removePlayPauseButtonCallback(IPauseButtonPressedCallback iPauseButtonPressedCallback) {
        callbacks.remove(iPauseButtonPressedCallback);
    }

    @Override
    protected synchronized  void invokePlayPauseButtonCallbacks() {
        for (IPauseButtonPressedCallback callback : callbacks) {
            callback.playPauseButtonPressed();
        }
    }

    @Override
    protected void onExiting() {
        controller.closeServer();

    }
}
