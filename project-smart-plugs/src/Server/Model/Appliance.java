package Server.Model;

import DA343A.VT26.projekt.LiveXYSeries;

public class Appliance {
    int currentConsumption;
    boolean connected = true;
    LiveXYSeries<Double> series;

    public Appliance(String key, int currentConsumption) {
        this.currentConsumption = currentConsumption;
        this.series = new LiveXYSeries<>(key, 20);
    }

    public synchronized boolean isConnected() {
        return connected;
    }

    public synchronized void setConnected(boolean connected) {
        this.connected = connected;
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
