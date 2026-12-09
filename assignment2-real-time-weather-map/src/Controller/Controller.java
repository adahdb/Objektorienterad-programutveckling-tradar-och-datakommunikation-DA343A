package Controller;
import Model.PauseButtonHandler;
import Model.PauseState;
import Model.WeatherFetchTask;
import View.AppGUI;
import se.mau.DA343A.VT26.assignment2.ImageResources;
import se.mau.DA343A.VT26.assignment2.IsLandFromMaskImage;
import se.mau.DA343A.VT26.assignment2.WeatherServer;

import java.awt.image.BufferedImage;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;

public class Controller {
    WeatherServer weatherServer;
    List<Integer> sensorIDs = new ArrayList<>();
    DataOutputStream dataOutputStream;
    DataInputStream dataInputStream;
    ImageResources imageResources;
    WeatherFetchTask weatherFetchTask;
    AppGUI appGUI;
    PauseState pauseState;

    public Controller() {
        this.pauseState = new PauseState();
        this.imageResources = new ImageResources();
        this.appGUI = new AppGUI(imageResources.getMapImage(),this);
        appGUI.startGUIOnNewThread();
        PauseButtonHandler pauseButtonHandler = new PauseButtonHandler(pauseState);
        appGUI.addPlayPauseButtonCallback(pauseButtonHandler);

        this.weatherServer = initServer();
        this.dataOutputStream = (DataOutputStream) weatherServer.getOutput();
        this.dataInputStream = (DataInputStream) weatherServer.getInput();
        requestSensors();
        this.sensorIDs = receiveAllSensors();
        this.weatherFetchTask = createWeatherFetchTask();
    }

    private WeatherFetchTask createWeatherFetchTask() {
        WeatherFetchTask weatherFetchTask = new WeatherFetchTask(dataInputStream, dataOutputStream, sensorIDs, appGUI, pauseState);
        Timer timer = new Timer();
        timer.schedule(weatherFetchTask,0,500);
        return weatherFetchTask;
    }

    public void requestSensors() {
       try {
           dataOutputStream.writeInt(2);
           dataOutputStream.writeInt(1);
           dataOutputStream.flush();

       } catch (IOException e) {
           throw new RuntimeException(e);
       }
   }

    public List<Integer> receiveAllSensors() {
        List<Integer> sensorIDs = new ArrayList<>();
        try {
            System.out.println("Version "+dataInputStream.readInt());
            System.out.println("Message Type "+dataInputStream.readInt());
            int numberOfSensors = dataInputStream.readInt();

            for (int i = 0; i < numberOfSensors; i++) {
                sensorIDs.add(dataInputStream.readInt());
                dataInputStream.readUTF();
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return sensorIDs;
    }

    public WeatherServer initServer() {
        BufferedImage maskedMap = imageResources.getMapIsLandMaskImage();
        IsLandFromMaskImage isLandFromMaskImage = new IsLandFromMaskImage(maskedMap);

        try {
            weatherServer = new WeatherServer(isLandFromMaskImage);
        } catch (InvalidParameterException e) {
            System.out.println("Invalid");
        }

        Thread weatherServerThread = new Thread(weatherServer);
        weatherServerThread.start();

        return weatherServer;
    }

    public void closeServer(){
        try {
            weatherServer.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
