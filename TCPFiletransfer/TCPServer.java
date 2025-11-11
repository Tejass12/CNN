import java.io.*;
import java.net.*;

public class TCPServer {
    public static void main(String[] args) {
        try {
            // Create server socket
            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("Server started. Waiting for client connection...");

            Socket socket = serverSocket.accept();
            System.out.println("Client connected.");

            // Input stream from client
            DataInputStream dis = new DataInputStream(socket.getInputStream());

            // Receive file name and size
            String fileName = dis.readUTF();
            long fileSize = dis.readLong();

            // Save received file
            FileOutputStream fos = new FileOutputStream("received_" + fileName);

            byte[] buffer = new byte[4096];
            int bytesRead;
            long totalRead = 0;

            System.out.println("Receiving file: " + fileName + " (" + fileSize + " bytes)");

            // Read file data and write to file
            while (totalRead < fileSize && (bytesRead = dis.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
                totalRead += bytesRead;
            }

            fos.close();
            System.out.println("File received successfully as 'received_" + fileName + "'");

            // Display content of the received file
            System.out.println("\n--- File Content ---");
            BufferedReader br = new BufferedReader(new FileReader("received_" + fileName));
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();
            System.out.println("--- End of File ---");

            // Close connections
            dis.close();
            socket.close();
            serverSocket.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
