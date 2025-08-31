/* 
Client & server in centralized environment 
-------------------------------------------------------
Server Code=>
---------------------
*/

import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(5000)) {
            System.out.println("Server is running and waiting for a client connection...");

            // Accept client connection
            Socket socket = serverSocket.accept();
            System.out.println("Client connected!");

            // Input and output streams for communication
            BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);

            String message;
            while ((message = input.readLine()) != null) {
                System.out.println("Client: " + message);

                // If the client sends "exit", close the connection
                if (message.equalsIgnoreCase("exit")) {
                    System.out.println("Client has disconnected.");
                    break;
                }

                // Respond to the client
                output.println("Server received: " + message);
            }

            // Close resources
            input.close();
            output.close();
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
