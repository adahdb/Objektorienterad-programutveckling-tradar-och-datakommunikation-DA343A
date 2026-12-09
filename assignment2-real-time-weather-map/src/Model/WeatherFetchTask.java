package Model;

import View.AppGUI;
import se.mau.DA343A.VT26.assignment2.GridTemperature;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;

public class WeatherFetchTask extends TimerTask {
    DataInputStream dataInputStream;
    DataOutputStream dataOutputStream;
    List<Integer> sensorIDs;
    ConcurrentHashMap<Integer, GridTemperature> sensorValues;
    AppGUI appGUI;
    PauseState pauseState;

    public WeatherFetchTask(DataInputStream dataInputStream, DataOutputStream dataOutputStream, List<Integer> sensorIDs, AppGUI appGUI, PauseState pauseState) {
        this.dataInputStream = dataInputStream;
        this.dataOutputStream = dataOutputStream;
        this.sensorIDs = sensorIDs;
        this.sensorValues = new ConcurrentHashMap<>();
        this.appGUI = appGUI;
        this.pauseState = pauseState;
    }
    @Override
    public void run() {
        if (!pauseState.getPausedStatus()) {
            sensorValues =  fetchSensorValues();
        }
    }

    public ConcurrentHashMap fetchSensorValues() {

        for (Integer sensorID : sensorIDs) {
            try {
                dataOutputStream.writeInt(2);
                dataOutputStream.writeInt(3);
                dataOutputStream.writeInt(sensorID);
                dataOutputStream.flush();

                dataInputStream.readInt();
                dataInputStream.readInt();
                dataInputStream.readInt();
                int row = dataInputStream.readInt();
                int col = dataInputStream.readInt();
                double sensorValue = dataInputStream.readDouble();

                GridTemperature gridTemperature = new GridTemperature(row,col,sensorValue);
                sensorValues.put(sensorID, gridTemperature);
                appGUI.setTemperature(gridTemperature);

            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        }
        appGUI.repaint();
        return sensorValues;
    }
}
