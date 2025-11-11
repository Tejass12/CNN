import java.util.Scanner;

public class SubnettingDemo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter IP address (e.g. 192.168.1.0): ");
        String ipAddress = sc.nextLine();

        System.out.print("Enter CIDR notation (e.g. 24 for /24): ");
        int cidr = sc.nextInt();

        int mask = 0xffffffff << (32 - cidr);
        int value = mask;

        int octet1 = ((value >>> 24) & 255);
        int octet2 = ((value >>> 16) & 255);
        int octet3 = ((value >>> 8) & 255);
        int octet4 = (value & 255);

        String subnetMask = octet1 + "." + octet2 + "." + octet3 + "." + octet4;
        int numberOfHosts = (int) Math.pow(2, (32 - cidr)) - 2;

        // ✅ Print the results
        System.out.println("\n--- Subnet Calculation Result ---");
        System.out.println("IP Address: " + ipAddress);
        System.out.println("CIDR Notation: /" + cidr);
        System.out.println("Subnet Mask: " + subnetMask);
        System.out.println("Number of Hosts: " + numberOfHosts);

        sc.close();
    }
}
