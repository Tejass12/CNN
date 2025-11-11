import java.io.*;
import java.net.*;

public class UDPServer {
    public static void main(String[] args) {
        DatagramSocket socket = null;
        try {
            int port = 5005;
            socket = new DatagramSocket(port);
            System.out.println("[*] UDP Server started. Waiting for file...");

            byte[] buffer = new byte[1024];

            // Step 1: Receive file name
            DatagramPacket fileNamePacket = new DatagramPacket(buffer, buffer.length);
            socket.receive(fileNamePacket);
            String fileName = new String(fileNamePacket.getData(), 0, fileNamePacket.getLength());
            System.out.println("[+] Receiving file: " + fileName);

            // Step 2: Receive file data
            FileOutputStream fos = new FileOutputStream("received_" + fileName);
            while (true) {
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet);
                String message = new String(packet.getData(), 0, packet.getLength());

                // End of file signal
                if (message.equals("END")) {
                    System.out.println("[*] File transfer complete.");
                    break;
                }

                fos.write(packet.getData(), 0, packet.getLength());
            }

            fos.close();

            // Step 3: Print the contents of the received file
            System.out.println("\n===== File Content =====");
            BufferedReader br = new BufferedReader(new FileReader("received_" + fileName));
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();
            System.out.println("========================");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (socket != null) socket.close();
        }
    }
}
