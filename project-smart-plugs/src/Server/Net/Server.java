package Server.Net;

import DA343A.VT26.projekt.net.ListeningSocketConnectionWorker;
import DA343A.VT26.projekt.net.ListeningTCP4Socket;
import Server.Controller.ServerController;

public class Server extends ListeningTCP4Socket {
    ServerController serverController;

    public Server(ServerController serverController) {
        super(5555);
        this.serverController = serverController;
    }

    @Override
    public ListeningSocketConnectionWorker newConnectionFromClient() {
        return new ClientConnectionWorker(serverController);
    }
}
