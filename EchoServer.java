// Harry Joseph
// Student Number: N00881767
// Lab 5 

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.URL;
import java.util.Scanner;

public class EchoServer {
    public static void main(String[] args) throws IOException {
        
        DatagramSocket socket = new DatagramSocket(5000);
        byte[] buffer = new byte[1024];

        System.out.println("Echo Server is running on port 5000...");

        while (true) {
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
            
            // receive the packet first
            socket.receive(packet);
            
            String received = new String(packet.getData(), 0, packet.getLength());
            System.out.println("Received: " + received); 
            
            if (received.trim().equals("end")) { 
                System.out.println("Server shutting down...");
                break; 
            }
            
            // Fetch quote from web api
            Scanner s = new Scanner(new URL("http://api.quotable.io/random?tags=technology").openStream());
            String webData = s.useDelimiter("\\A").next();
            s.close();
            
            // Send the quote back to the client
            byte[] sendData = webData.getBytes();
            DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, packet.getAddress(), packet.getPort());
            socket.send(sendPacket);
        }
        socket.close();
    }
}
