/* 
Client & server in centralized environment 
-------------------------------------------------------
Client Code=>
-----------------------
*/

import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 5000)) {
            System.out.println("Connected to the server.");

            // Input and output streams for communication
            BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);

            // Reader to take input from the console
            BufferedReader consoleReader = new BufferedReader(new InputStreamReader(System.in));

            String message;
            while (true) {
                System.out.print("Enter a message (type 'exit' to quit): ");
                message = consoleReader.readLine();

                // Send the message to the server
                output.println(message);

                // If the user types "exit", terminate the connection
                if (message.equalsIgnoreCase("exit")) {
                    System.out.println("Disconnected from the server.");
                    break;
                }

                // Receive the server's response
                String response = input.readLine();
                System.out.println("Server: " + response);
            }

            // Close resources
            input.close();
            output.close();
            consoleReader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
