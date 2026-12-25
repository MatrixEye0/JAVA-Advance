import java.net.*;
import java.util.Arrays;

public class network {
    public static void main(String[] args) throws Exception {
        InetAddress ip = InetAddress.getLocalHost();

        System.out.println("Host Name: " + ip.getHostName());
        System.out.println("IP Address: " + ip.getHostAddress());

        // Pass a hostname String and use Arrays.toString() to print the returned array
        InetAddress[] allAddresses = InetAddress.getAllByName(ip.getHostName());
        System.out.println("All Addresses: " + Arrays.toString(allAddresses));
    }
}
