package Server.Net;

import DA343A.VT26.projekt.net.ListeningSocketConnectionWorker;
import DA343A.VT26.projekt.net.SecurityTokens;
import Server.Controller.ServerController;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.net.SocketAddress;

public class ClientConnectionWorker implements ListeningSocketConnectionWorker {
    SecurityTokens securityTokens = new SecurityTokens("YOUR_PROJECT_ID");
    ServerController serverController;
    String applianceName;
    int applianceID;
    String applianceKey;

    public ClientConnectionWorker(ServerController controller) {
        this.serverController = controller;
    }

    @Override
    public void newConnection(SocketAddress socketAddress, DataInput dataInput, DataOutput dataOutput) {

        try {
            String key = dataInput.readUTF();
            if(!securityTokens.verifyToken(key)) {
                serverController.log("Invalid token from: " + socketAddress);
                return;
            }

            applianceName = dataInput.readUTF();
            applianceID = dataInput.readInt();
            int initialConsumption = dataInput.readInt();
            applianceKey = serverController.createAppliance(applianceName,applianceID, initialConsumption);
            serverController.log("Client ["+ applianceName + " (ID: " + applianceID +")] has Connected");

            while(true) {
                int currentConsumption = dataInput.readInt();
                serverController.addValue(currentConsumption, applianceKey);
            }

        } catch (IOException e) {
            if (applianceKey != null) {
                serverController.applianceDisconnected(applianceKey);
            }
            serverController.log("Client ["+ applianceName + " (ID: " + applianceID +")] has Disconnected");
        }

    }
}
