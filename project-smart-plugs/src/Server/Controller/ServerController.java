package Server.Controller;

import DA343A.VT26.projekt.ServerGUI;
import DA343A.VT26.projekt.UnixTime;
import Server.Model.Appliance;
import Server.Net.Server;

import javax.swing.*;
import java.util.HashMap;

public class ServerController {
    ServerGUI serverGUI;
    Server server;
    HashMap<Integer, Appliance> appliances;

    public ServerController() {
        this.server = new Server(this);
        Thread serverThread = new Thread(server);
        this.serverGUI = new ServerGUI("SmartPlugs Server");
        this.appliances = new HashMap<>();
        serverGUI.createAndShowUI();
        serverThread.start();

        timerTask();
    }

    public synchronized void addValue(int currentConsumption, int applianceID) {
        appliances.get(applianceID).setCurrentConsumption(currentConsumption);
    }

    public void log(String message) {
        serverGUI.addLogMessage(message);

    }

    public synchronized void createAppliance(String applianceName, int applianceID, int initialConsumption) {
        Appliance appliance = new Appliance(applianceName, applianceID,initialConsumption);
        appliances.put(applianceID,appliance);
        SwingUtilities.invokeLater(() -> serverGUI.addSeries(appliance.getSeries()));

    }

    private void timerTask() {
        Timer timer = new Timer(1000, e -> {
            double time = new UnixTime().getUnixTime();
            int total = 0;
            for (Appliance appliance : appliances.values()) {
                double consumption = appliance.getCurrentConsumption();
                appliance.getSeries().addValue(time, consumption);
                total += consumption;
            }
            serverGUI.setTotalConsumption(total);
        });
        timer.start();

    }
}
