# Lab 5: Wireless Structure & Java Datagram Analysis
**Name:** Harry Joseph
**Student Number:** N00881767

## Source Code Files
- [EchoServer.java](./EchoServer.java)
- [EchoServer.class](./EchoServer.class)
- [EchoClient.java](./EchoClient.java)
- [EchoClient.class](./EchoClient.class)

## Part 1: Capturing WiFi Frames

### Step 2.1: Analyze Beacon Frames
I used the filter `wlan.fc.type_subtype == 0x08` to find the Beacon frames in Wireshark. By expanding the IEEE 802.11 management frame section, I found the SSID and Beacon Interval:

### Screenshot 1:
![Step 2.1 - Beacon Frames](images/screenshot1.png)

### Step 2.2: Analyze the 3-Address Structure
I used the filter `wlan.fc.type == 2` to look at Data Frames. When I expanded the IEEE 802.11 Data tab, I found the following information:
- **SSID:** `Coherer`
- **Beacon Interval:** `0.102400 [Seconds]`
- **MAC Address 1 (Receiver):** `01:80:c2:00:00:00`
- **MAC Address 2 (Transmitter):** `00:0c:41:82:b2:55`
- **MAC Address 3 (BSSID):** `00:0c:41:82:b2:55`

### Screenshot 2:
![Step 2.2 - 3 Address Structure](images/screenshot2.png)

---

## Part 2: Java UDP Echo Application

### Step 3.2: Testing the Echo UDP Connection
I created an EchoServer running on port 5000. When I ran my client script, the server received my message "Wireless-Lab_test" and Wireshark successfully captured the UDP packet on the loopback adapter.

### Screenshots 3 & 4:
![Phase 2 - Terminal Output](images/screenshot3.png) 
![Phase 2 - Wireshark Capture](images/screenshot4.png)

---

## Part 3: The Web Service Improvement

### Step 4.2: Quotable API Output
I updated `EchoServer.java` so that it hits the Quotable web API whenever it receives a UDP packet. It downloads a technology quote and sends the JSON back to the client. Here is the output proving it works:

### Screenshots 5 & 6:
![Phase 3 - Quote Terminal](images/screenshot5.png)
![Phase 3 - Quote Final Output](images/screenshot6.png)

---

## Concept Questions

### 1. 3-Address Logic
**Why does an 802.11 frame require a "Third Address" (Address 3) while a standard wired Ethernet frame only uses two?**
A wireless frame needs three addresses because devices connect to the network through an Access Point acting as an intermediate bridge. The frame needs the actual source MAC, the true destination MAC, but also the physical MAC of the AP it is currently routing through.

### 2. Encapsulation 
**How many bytes of overhead (Headers) were added by the UDP and IP layers combined?**
The IP header is 20 bytes and the UDP header is 8 bytes, so combined they add 28 bytes of overhead to the original payload.

### 3. Java UDP Objects 
**What is the specific purpose of the DatagramPacket object compared to the DatagramSocket object?**
The `DatagramSocket` is the physical connection mapped to a port on the computer to send and listen for data (like a physical mailbox). The `DatagramPacket` is the container/envelope that physically holds the byte array payload and destination IP address.

### 4. TCP Wireless Impact
**According to Chapter 7 lecture slides, why does TCP's performance drop on wireless links when bit errors occur, even if there is no actual network congestion?**
TCP algorithms assume that whenever a packet is lost, it is because of network congestion. If a wireless connection drops a packet just because of weak signal or interference, TCP still assumes the network is congested and unnecessarily cuts its transmission speed in half.
