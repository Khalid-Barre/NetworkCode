package warehouse;

import java.io.*;
import java.net.*;

public class CustomerA {
    public static void main(String[] args) throws IOException {

        Socket clientSocket = null;
        PrintWriter out = null;
        BufferedReader in = null;
        int serverPort = 4545;
        String serverHost = "localhost";
        String clientID = "CustomerA";

        try {
            clientSocket = new Socket(serverHost, serverPort);
            out = new PrintWriter(clientSocket.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
        } catch (UnknownHostException e) {
            System.err.println("Don't know about host: " + serverHost);
            System.exit(1);
        } catch (IOException e) {
            System.err.println("Couldn't get I/O for the connection to: " + serverPort);
            System.exit(1);
        }

        BufferedReader stdIn = new BufferedReader(new InputStreamReader(System.in));
        String fromServer;
        String fromUser;

        System.out.println("Initialised " + clientID + " client and IO connections");

        while (true) {
            fromUser = stdIn.readLine();
            if (fromUser != null) {
                System.out.println(clientID + " sending " + fromUser + " to WarehouseServer");
                out.println(fromUser);
            }
            fromServer = in.readLine();
            System.out.println(clientID + " received " + fromServer + " from WarehouseServer");
        }
    }
}
