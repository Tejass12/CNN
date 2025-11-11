import java.io.*;
import java.net.*;

public class UDPClient {
    public static void main(String[] args) {
        DatagramSocket socket = null;
        try {
            InetAddress serverAddress = InetAddress.getByName("127.0.0.1"); // Change IP for another machine
            int serverPort = 5005;

            socket = new DatagramSocket();

            // Specify the text file to send
            String fileName = "sample.txt";
            File file = new File(fileName);
            if (!file.exists()) {
                System.out.println("[-] File not found: " + fileName);
                return;
            }

            // Step 1: Send file name
            byte[] fileNameBytes = fileName.getBytes();
            DatagramPacket fileNamePacket = new DatagramPacket(fileNameBytes, fileNameBytes.length, serverAddress, serverPort);
            socket.send(fileNamePacket);
            System.out.println("[*] Sending file: " + fileName);

            // Step 2: Send file data
            FileInputStream fis = new FileInputStream(file);
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                DatagramPacket sendPacket = new DatagramPacket(buffer, bytesRead, serverAddress, serverPort);
                socket.send(sendPacket);
            }

            // Step 3: Send end-of-file signal
            byte[] endData = "END".getBytes();
            DatagramPacket endPacket = new DatagramPacket(endData, endData.length, serverAddress, serverPort);
            socket.send(endPacket);

            System.out.println("[+] File sent successfully.");

            fis.close();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (socket != null) socket.close();
        }
    }
}
