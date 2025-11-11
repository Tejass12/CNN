// File: DNSLookup.java
import java.net.*;
import java.util.Scanner;

public class DNSLookup {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== DNS Lookup Program =====");
        System.out.println("1. Find IP address from Domain name");
        System.out.println("2. Find Domain name from IP address");
        System.out.print("Enter your choice (1 or 2): ");
        int choice = sc.nextInt();
        sc.nextLine(); // consume newline

        try {
            if (choice == 1) {
                // Forward Lookup: Domain → IP
                System.out.print("Enter domain name (e.g. www.google.com): ");
                String domain = sc.nextLine();

                InetAddress inetAddress = InetAddress.getByName(domain);
                System.out.println("IP Address : " + inetAddress.getHostAddress());

            } else if (choice == 2) {
                // Reverse Lookup: IP → Domain
                System.out.print("Enter IP address (e.g. 8.8.8.8): ");
                String ip = sc.nextLine();

                InetAddress inetAddress = InetAddress.getByName(ip);
                System.out.println("Domain Name : " + inetAddress.getHostName());

            } else {
                System.out.println("Invalid choice!");
            }
        } catch (UnknownHostException e) {
            System.out.println("Error: Unable to resolve. " + e.getMessage());
        }

        sc.close();
    }
}
