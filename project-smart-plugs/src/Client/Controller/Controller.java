package Client.Controller;

import Client.Model.Appliance;
import Client.Net.ApplianceWorker;
import Client.View.ApplianceControlGUI;
import Client.View.ApplianceSetup;

import java.util.ArrayList;
import java.util.List;

public class Controller {
    ApplianceSetup applianceSetup;
    List<Appliance> userAppliances = new ArrayList<>();
    List<ApplianceControlGUI> userApplianceGUIs = new ArrayList<>();
    List<ApplianceWorker> applianceWorkers = new ArrayList<>();
    int applianceID = 0;

    public Controller() {
        applianceSetup = new ApplianceSetup(this);
    }

    public void createAppliance(String applianceName) {
        Appliance appliance = new Appliance(applianceName, applianceID);
        userAppliances.add(appliance);

        userApplianceGUIs.add(new ApplianceControlGUI(appliance.getApplianceID(),appliance.getMaxPowerConsumption(),appliance.getApplianceImage(),this, applianceName));

        ApplianceWorker applianceWorker = new ApplianceWorker(appliance.getApplianceID(), appliance.getQueue(),appliance.getName());
        Thread thread = new Thread(applianceWorker);
        thread.start();
        applianceWorkers.add(applianceWorker);

        applianceID ++;
    }

    public void updateConsumption(int applianceID, int value) {
        for (Appliance appliance : userAppliances) {
            if (appliance.getApplianceID() == applianceID) {
                appliance.addToQueue(value);
            }
        }
    }

    public void closeConnection(int applianceID) {
        for (ApplianceWorker applianceWorker : applianceWorkers) {
            if (applianceWorker.getApplianceID() == applianceID) {
                applianceWorker.disconnect();
            }
        }
    }
}
