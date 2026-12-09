package Client.View;

import Client.Controller.Controller;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ApplianceSetup {
    JFrame jFrame;
    JPanel jPanelTop;
    JPanel jPanelBottom;
    JLabel label1;
    JLabel label2;
    JComboBox dropDownMenu;
    Controller controller;

    public ApplianceSetup(Controller controller) {
        this.controller = controller;
        createGui();
        captureUserClick();
    }

    public void createGui() {
        jFrame = new JFrame("Setup");
        jPanelTop = new JPanel();
        jPanelBottom = new JPanel();
        dropDownMenu = new JComboBox();
        label1 = new JLabel();
        label2 = new JLabel();

        BoxLayout boxLayout = new BoxLayout(jFrame.getContentPane(), BoxLayout.Y_AXIS);
        BoxLayout panelLayout = new BoxLayout(jPanelBottom, BoxLayout.Y_AXIS);
        jFrame.setLayout(boxLayout);
        jPanelBottom.setLayout(panelLayout);

        jPanelTop.setMaximumSize(new Dimension(500, 250));
        jPanelBottom.setMaximumSize(new Dimension(500, 250));

        dropDownMenu.setPreferredSize(new Dimension(300, 30));
        dropDownMenu.setMaximumSize(new Dimension(300, 30));

        label1.setAlignmentX(Component.CENTER_ALIGNMENT);
        label2.setAlignmentX(Component.CENTER_ALIGNMENT);
        dropDownMenu.setAlignmentX(Component.CENTER_ALIGNMENT);

        label1.setText("Add Your Appliances");
        label2.setText("Select The Appliance To Add");

        dropDownMenu.addItem("Microwave");
        dropDownMenu.addItem("Laptop");
        dropDownMenu.addItem("Refrigerator");
        dropDownMenu.addItem("TV");
        dropDownMenu.addItem("Desktop");
        dropDownMenu.addItem("Led Light Bulb");

        jFrame.add(jPanelTop);
        jFrame.add(jPanelBottom);

        jPanelTop.add(label1);
        jPanelBottom.add(label2);
        jPanelBottom.add(dropDownMenu);

        jFrame.setSize(400, 400);
        jFrame.setVisible(true);
    }

    public void captureUserClick() {
        dropDownMenu.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String userChoice = (String) dropDownMenu.getSelectedItem();
                controller.createAppliance(userChoice);
            }
        });
    }


}
