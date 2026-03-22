// Harry Joseph
// Student Number: N00881767
// Lab 5 

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class EchoClient {
    public static void main(String[] args) throws IOException {
        DatagramSocket socket = new DatagramSocket();
        InetAddress address = InetAddress.getByName("127.0.0.1");
        
        // This is the message I want to send
        String message = "Wireless-Lab_test";
        byte[] buffer = message.getBytes();
        
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length, address, 5000);
        
        System.out.println("Sending: " + message);
        socket.send(packet);
        
        // Wait to get the echo/quote back
        byte[] receiveBuffer = new byte[1024];
        DatagramPacket receivePacket = new DatagramPacket(receiveBuffer, receiveBuffer.length);
        socket.receive(receivePacket);
        
        String received = new String(receivePacket.getData(), 0, receivePacket.getLength());
        System.out.println("Received back from server: " + received);
        
        socket.close();
    }
}
