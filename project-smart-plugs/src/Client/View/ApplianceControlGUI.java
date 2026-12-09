package Client.View;

import Client.Controller.Controller;
import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class ApplianceControlGUI {
    String applianceName;
    int applianceID;
    int maxPowerConsumption;
    Controller controller;
    JLabel wattLabel;
    JSlider jSlider;
    JFrame jFrame;
    JPanel jPanelTop;
    JPanel jPanelBottom;

    public ApplianceControlGUI(int applianceID, int maxPowerConsumption, ImageIcon image, Controller controller, String applianceName) {
        this.applianceID = applianceID;
        this.maxPowerConsumption = maxPowerConsumption;
        this.controller = controller;
        this.applianceName = applianceName;
        createGui(image);
        captureSliderChange();
        closeWindowOnExit();
    }

    private void createGui(ImageIcon image) {
        jFrame = new JFrame(applianceName);
        jPanelTop = new JPanel();
        jPanelBottom = new JPanel();
        jSlider = new JSlider(0, maxPowerConsumption);
        wattLabel = new JLabel("0 W");
        JLabel nameLabel = new JLabel(applianceName);
        JLabel imageLabel = new JLabel(image);

        BoxLayout boxLayout = new BoxLayout(jFrame.getContentPane(), BoxLayout.Y_AXIS);
        BoxLayout topLayout = new BoxLayout(jPanelTop, BoxLayout.Y_AXIS);
        BoxLayout bottomLayout = new BoxLayout(jPanelBottom, BoxLayout.Y_AXIS);
        jFrame.setLayout(boxLayout);
        jPanelTop.setLayout(topLayout);
        jPanelBottom.setLayout(bottomLayout);
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);


        imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        jSlider.setAlignmentX(Component.CENTER_ALIGNMENT);
        wattLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        jPanelTop.setMaximumSize(new Dimension(400, 250));
        jPanelBottom.setMaximumSize(new Dimension(400, 250));
        jSlider.setMaximumSize(new Dimension(300, 40));
        jSlider.setValue(0);

        jPanelTop.add(nameLabel);
        jPanelTop.add(imageLabel);
        jPanelBottom.add(wattLabel);
        jPanelBottom.add(jSlider);

        jFrame.add(jPanelTop);
        jFrame.add(jPanelBottom);

        jFrame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        jFrame.setSize(400, 400);
        jFrame.setVisible(true);
    }

    private void captureSliderChange() {
        jSlider.addChangeListener(e -> {
            int value = jSlider.getValue();
            wattLabel.setText(value + " W");
            controller.updateConsumption(applianceID, value);
        });
    }

    private void closeWindowOnExit() {
        jFrame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                controller.closeConnection(applianceID);
                jFrame.dispose();
            }
        });
    }

}