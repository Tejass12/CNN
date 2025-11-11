import java.io.*;
import java.net.*;

public class HelloServer {
    public static void main(String[] args) {
        try {
            // Create server socket on port 5000
            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("Server is waiting for client connection...");

            // Accept client connection
            Socket socket = serverSocket.accept();
            System.out.println("Client connected from: " + socket.getInetAddress());

            // Setup input and output streams
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            // Receive client name
            String clientName = in.readLine();
            System.out.println("Client's name is: " + clientName);

            // Send personalized message to client
            out.println("Hello " + clientName + ", this is the Server! Welcome!");

            // Close connections
            socket.close();
            serverSocket.close();
            System.out.println("Connection closed.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
