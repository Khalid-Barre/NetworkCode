package warehouse;

import java.net.*;
import java.io.*;

public class WarehouseServerThread extends Thread {

    private Socket clientSocket = null;
    private SharedWarehouseState sharedWarehouse;
    private String threadName;

    // Constructor
    public WarehouseServerThread(Socket clientSocket, String threadName, SharedWarehouseState sharedWarehouse) {
        this.clientSocket = clientSocket;
        this.threadName = threadName;
        this.sharedWarehouse = sharedWarehouse;
    }

    public void run() {
        try {
            System.out.println(threadName + " initialising.");
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            String inputLine, outputLine;

            while ((inputLine = in.readLine()) != null) {
                try {
                    // Acquire lock before accessing shared warehouse
                    sharedWarehouse.acquireLock();

                    // Process the input according to protocol
                    outputLine = sharedWarehouse.processInput(threadName, inputLine);

                    // Send response back to client
                    out.println(outputLine);

                    // Release lock
                    sharedWarehouse.releaseLock();

                } catch (InterruptedException e) {
                    System.err.println("Failed to get lock when reading: " + e);
                }
            }

            // Close streams and socket when done
            out.close();
            in.close();
            clientSocket.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

