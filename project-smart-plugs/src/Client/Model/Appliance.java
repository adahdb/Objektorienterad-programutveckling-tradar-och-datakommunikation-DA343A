package Client.Model;

import Client.Controller.Controller;
import DA343A.VT26.projekt.Queue;

import javax.swing.*;


public class Appliance {
    String applianceName;
    ImageResources imageResources;
    ImageIcon applianceImage;
    int maxPowerConsumption;
    int applianceID;
    Queue<Integer> queue;

    public Appliance(String applianceName, int applianceID) {
        this.applianceName = applianceName;
        this.applianceID = applianceID;
        this.imageResources = new ImageResources();
        this.queue = new Queue<>();

        createAppliance(applianceName);
    }

    private void createAppliance(String applianceName) {
        switch (applianceName) {
            case ("Led Light Bulb"):
                applianceImage = imageResources.getLedLightBulb();
                maxPowerConsumption = 15;
                break;
            case ("Laptop"):
                applianceImage = imageResources.getLaptop();
                maxPowerConsumption = 30;
                break;
            case ("Desktop"):
                applianceImage = imageResources.getDesktop();
                maxPowerConsumption = 200;
                break;
            case ("TV"):
                applianceImage = imageResources.getTv();
                maxPowerConsumption = 150;
                break;
            case ("Refrigerator"):
                applianceImage = imageResources.getRefrigerator();
                maxPowerConsumption = 250;
                break;
            case ("Microwave"):
                applianceImage = imageResources.getMicrowave();
                maxPowerConsumption = 1000;
                break;
        }
    }

    public int getApplianceID() {
        return applianceID;
    }

    public int getMaxPowerConsumption() {
        return maxPowerConsumption;
    }

    public ImageIcon getApplianceImage() {
        return applianceImage;
    }

    public void setApplianceID(int applianceID) {
        this.applianceID = applianceID;
    }

    public void addToQueue(int value) {
        queue.put(value);
    }

    public Queue<Integer> getQueue() {
        return queue;
    }

    public String getName() {
        return applianceName;
    }
}
