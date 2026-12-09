package Server.Controller;

import DA343A.VT26.projekt.ServerGUI;
import DA343A.VT26.projekt.UnixTime;
import Server.Model.Appliance;
import Server.Net.Server;

import javax.swing.*;
import java.util.concurrent.ConcurrentHashMap;

public class ServerController {
    ServerGUI serverGUI;
    Server server;
    ConcurrentHashMap<String, Appliance> appliances;

    public ServerController() {
        this.server = new Server(this);
        Thread serverThread = new Thread(server);
        this.serverGUI = new ServerGUI("SmartPlugs Server");
        this.appliances = new ConcurrentHashMap<>();
        serverGUI.createAndShowUI();
        serverThread.start();

        timerTask();
    }

    public void addValue(int currentConsumption, String key) {
        appliances.get(key).setCurrentConsumption(currentConsumption);
    }

    public void applianceDisconnected(String key) {
        Appliance appliance = appliances.get(key);
        if (appliance != null) {
            appliance.setCurrentConsumption(0);
            appliance.setConnected(false);
        }
    }

    public void log(String message) {
        serverGUI.addLogMessage(message);

    }

    public synchronized String createAppliance(String applianceName, int applianceID, int initialConsumption) {
        String key = applianceName + " " + applianceID;
        Appliance existing = appliances.get(key);
        if (existing != null && !existing.isConnected()) {
            // a reconnect continues on its original series
            existing.setCurrentConsumption(initialConsumption);
            existing.setConnected(true);
            return key;
        }
        // another client process can use the same name and ID, so give it its own entry
        String uniqueKey = key;
        int number = 2;
        while (appliances.containsKey(uniqueKey)) {
            uniqueKey = key + " (" + number + ")";
            number++;
        }
        Appliance appliance = new Appliance(uniqueKey, initialConsumption);
        appliances.put(uniqueKey, appliance);
        SwingUtilities.invokeLater(() -> serverGUI.addSeries(appliance.getSeries()));
        return uniqueKey;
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
