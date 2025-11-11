import java.io.*;
import java.net.*;
import java.util.Scanner;

public class HelloClient {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);

            // Ask user for their name
            System.out.print("Enter your name: ");
            String name = sc.nextLine();

            // Connect to server (change IP to your server’s LAN IP if needed)
            Socket socket = new Socket("127.0.0.1", 5000);
            System.out.println("Connected to server.");

            // Setup input/output streams
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            // Send client name to server
            out.println(name);

            // Receive server response
            String serverResponse = in.readLine();
            System.out.println("Server says: " + serverResponse);

            // Close all
            socket.close();
            sc.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
