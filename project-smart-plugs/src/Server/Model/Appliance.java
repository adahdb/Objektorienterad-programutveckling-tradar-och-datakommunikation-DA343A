package Server.Model;

import DA343A.VT26.projekt.LiveXYSeries;

public class Appliance {
    String applianceName;
    int applianceID;
    int currentConsumption;
    LiveXYSeries<Double> series;

    public Appliance(String applianceName, int applianceID, int currentConsumption) {
        this.applianceName = applianceName;
        this.applianceID = applianceID;
        this.currentConsumption = currentConsumption;
        this.series = new LiveXYSeries<>(applianceName + " " + applianceID, 20);
    }

    public synchronized void setCurrentConsumption(int currentConsumption) {
        this.currentConsumption = currentConsumption;
    }

    public synchronized int getCurrentConsumption() {
        return currentConsumption;
    }

    public LiveXYSeries<Double> getSeries() {
        return series;
    }

}
