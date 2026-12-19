The OSI (Open Systems Interconnection)model describes how data is transmitted between devices across a network.  

![alt text](<OSI Layer Data Flow to Google Server.png>)

![alt text](<OSI Model_ Google Connection Flow.png>)

## 1. OSI Model – 7 Layers

| Layer | Name | Function | Protocols | More Details |
|---:|---|---|---|---|
| 7 | Application | Provides network services to applications. | HTTP, HTTPS, DNS, FTP, SMTP, SSH | Web browsing, domain name lookup, file transfer, email and remote login. |
| 6 | Presentation | Handles encryption, decryption, compression and data formatting. | TLS/SSL, JPEG, PNG, JSON, ASCII | Data encryption, converting data formats, compression and character encoding. |
| 5 | Session | Establishes, maintains and terminates communication sessions. | RPC, NetBIOS, SIP | Session establishment, authentication, session maintenance and reconnection. |
| 4 | Transport | Provides end-to-end communication, segmentation and port addressing. | TCP, UDP | TCP provides reliable delivery; UDP provides faster connectionless delivery. Uses port numbers. |
| 3 | Network | Handles logical IP addressing and packet routing. | IPv4, IPv6, ICMP, IPsec | IP addresses, routing between networks, packet forwarding and error reporting. |
| 2 | Data Link | Handles framing, MAC addressing and local network communication. | Ethernet (802.3), Wi-Fi (802.11), PPP | Frames, MAC addresses, error detection and communication within a local network. |
| 1 | Physical | Transmits raw bits through physical media. | Ethernet PHY, USB, Bluetooth PHY | Electrical signals, light pulses, radio waves, cables and transmission speeds. |



- #### layer 7,6 and 5 are taken care by `browser` itself `important`


`session` is basically stored in cookies and cache

`Segementation` --> if data is more like 10GB it is seperated into parts (Happens in `layer 4`)



## 2. Example – Accessing https://google.com

Assume you enter `https://google.com` in your browser.

### Step 1: DNS Resolution and Local Cache

Before contacting an external DNS server, your computer checks whether the domain's IP address is already available.

Typical lookup order:

1. **Browser DNS Cache** – Checks previously resolved domain names.
2. **OS DNS Cache** – Checks the operating system's DNS cache.
3. **Hosts File** – Checks manually configured hostname-to-IP mappings.
4. **Router / Configured DNS Resolver** – If no local result exists, the DNS query is sent to the configured DNS resolver, often through your router.

### Step 2: ISP DNS Resolver

- The DNS query reaches the ISP's recursive DNS resolver (unless you use another DNS provider).
- The resolver checks its DNS cache.
- If the record is not cached, it queries the DNS hierarchy:
  - Root DNS Server
  - TLD DNS Server (`.com`)
  - Authoritative DNS Server
- The authoritative DNS server provides the requested DNS record.
- The resolver returns the IP address and caches the result according to its TTL.

Example:

```text
Domain: google.com
Example IP: 142.250.183.14
```

### DNS Resolution Flow

```text
Browser
   |
   v
Browser DNS Cache
   |
   | Cache Miss
   v
OS DNS Cache
   |
   | Cache Miss
   v
Hosts File
   |
   | No Matching Entry
   v
Router / Configured DNS Resolver
   |
   v
ISP Recursive DNS Resolver
   |
   | Cache Miss
   v
Root DNS Server
   |
   v
.com TLD DNS Server
   |
   v
Authoritative DNS Server
   |
   v
IP Address Returned
   |
   v
Browser Connects to Server
```

**Note:** The router and ISP resolver are not always separate DNS servers. A router may forward DNS queries to the ISP resolver. You may also use public DNS providers such as Google DNS (`8.8.8.8`) or Cloudflare DNS (`1.1.1.1`). The full Root → TLD → Authoritative lookup is not required when a cache already has the answer.

### Step 3: TCP 3-Way Handshake (Layer 4)

After DNS resolution, the client establishes a TCP connection with the destination server on port `443`.

| Step | Communication | Description |
|---|---|---|
| 1 | SYN | Client requests a TCP connection |
| 2 | SYN-ACK | Server acknowledges and responds |
| 3 | ACK | Client acknowledges the response |

```text
Client                         Server
  |                               |
  | -------- SYN ---------------> |
  | <------ SYN-ACK ------------- |
  | -------- ACK ---------------> |
  |                               |
  |       TCP Connected           |
```

### Step 4: TLS Handshake

- Client and server negotiate TLS settings.
- Server sends its digital certificate.
- Client verifies the certificate.
- Both establish encryption keys.

### Step 5: HTTP Request (Layer 7)

```http
GET / HTTP/1.1
Host: google.com
```

Destination: `142.250.183.14:443`

### Step 6: Data Encapsulation (Layers 4–1)

| Layer | Processing | Example |
|---:|---|---|
| 7 | Application data | HTTP Request |
| 6 | Encryption | TLS Record |
| 5 | Session management | Session-related functions |
| 4 | TCP header | Source Port, Destination Port |
| 3 | IP header | Source IP, Destination IP |
| 2 | Frame header and trailer | Source MAC, Destination MAC, FCS |
| 1 | Physical transmission | Bits |


### Step 7: Network Transmission

- Your device sends frames to the local router (default gateway).
- The router forwards IP packets towards the destination.
- ISP networks and other internet routers forward packets towards Google's server.
- Layer 2 frames are recreated at each network hop.

### Step 8: Decapsulation (Server Side)

The server processes the received data from Layer 1 to Layer 7.

| Layer | Processing |
|---:|---|
| 1 | Receives physical signals |
| 2 | Processes frame and checks FCS |
| 3 | Processes destination IP |
| 4 | Processes TCP header |
| 5 | Session-related functions |
| 6 | TLS decrypts application data |
| 7 | Web server processes HTTP request |

### Step 9: HTTP Response

```http
HTTP/1.1 200 OK
Content-Type: text/html
```

The response travels back to your computer, and the browser displays the website.

