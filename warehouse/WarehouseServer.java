package warehouse;

import java.net.*;
import java.io.*;

public class WarehouseServer {
    public static void main(String[] args) throws IOException {

        ServerSocket warehouseServerSocket = null;
        boolean listening = true;
        String serverName = "WarehouseServer";
        int serverPort = 4545;

        // Create the shared object in the global scope
        SharedWarehouseState sharedWarehouse = new SharedWarehouseState();

        // Make the server socket
        try {
            warehouseServerSocket = new ServerSocket(serverPort);
        } catch (IOException e) {
            System.err.println("Could not start " + serverName + " on specified port.");
            System.exit(-1);
        }
        System.out.println(serverName + " started");

        // Accept clients and start threads (expecting four clients)
        while (listening) {
            new WarehouseServerThread(warehouseServerSocket.accept(), "CustomerA", sharedWarehouse).start();
            new WarehouseServerThread(warehouseServerSocket.accept(), "CustomerB", sharedWarehouse).start();
            new WarehouseServerThread(warehouseServerSocket.accept(), "Supplier", sharedWarehouse).start();
            // Optionally add another thread if you have a fourth client
            System.out.println("New " + serverName + " thread started.");
        }

        warehouseServerSocket.close();
    }
}

