import java.io.*;
import java.net.*;

public class TCPClient {
    public static void main(String[] args) {
        try {
            // Connect to server
            Socket socket = new Socket("localhost", 5000);
            System.out.println("Connected to server.");

            // File to send
            File file = new File("sample.txt"); // Make sure sample.txt exists
            if (!file.exists()) {
                System.out.println("File not found!");
                socket.close();
                return;
            }

            // Send file name and size
            DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
            dos.writeUTF(file.getName());
            dos.writeLong(file.length());

            // Send file data
            FileInputStream fis = new FileInputStream(file);
            byte[] buffer = new byte[4096];
            int bytesRead;

            System.out.println("Sending file: " + file.getName());
            while ((bytesRead = fis.read(buffer)) > 0) {
                dos.write(buffer, 0, bytesRead);
            }

            System.out.println("File sent successfully!");

            // Display file content before sending
            System.out.println("\n--- File Content Sent ---");
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();
            System.out.println("--- End of File ---");

            // Close all
            fis.close();
            dos.close();
            socket.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
