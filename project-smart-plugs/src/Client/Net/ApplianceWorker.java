package Client.Net;

import DA343A.VT26.projekt.Queue;
import DA343A.VT26.projekt.net.SecurityTokens;

import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

public class ApplianceWorker implements Runnable {
    int applianceID;
    Queue<Integer> queue;
    String applianceName;
    volatile Socket socket;
    volatile boolean stopped = false;

    public ApplianceWorker(int applianceID, Queue<Integer> queue, String name) {
        this.applianceID = applianceID;
        this.queue = queue;
        this.applianceName = name;
    }

    @Override
    public void run() {
        try {
            boolean connected = false;
            while (!connected && !stopped) {
                try {
                    System.out.println("Connecting...");
                    this.socket = new Socket("localhost",5555);
                    connected = true;
                    if (stopped) {
                        socket.close();
                        return;
                    }

                } catch (IOException e) {
                    System.out.println("Connection Failed...Retrying....");
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException ie) {
                        return;
                    }
                }
            }
            if (!connected) {
                return;
            }

            DataOutputStream out = new DataOutputStream(socket.getOutputStream());

            SecurityTokens securityTokens = new SecurityTokens("YOUR_PROJECT_ID");
            String token = securityTokens.generateToken();
            out.writeUTF(token);
            out.writeUTF(applianceName);
            out.writeInt(applianceID);
            out.writeInt(0);
            out.flush();

            while(true) {
                int value = queue.get();
                out.writeInt(value);
                out.flush();
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public int getApplianceID() {
        return applianceID;
    }

    public void disconnect() {
        stopped = true;
        if (socket == null) {
            return;
        }
        try {
            socket.close();
        } catch (IOException e) {
            return;
        }
    }
}
