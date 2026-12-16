#### Used this video for networking Basics

https://www.youtube.com/watch?v=z_CU-IeOEzU

1. IP
2. MAC
3. SWITCH
4. ROUTER
5. SUBNET
6. Router Gateway
7. Firewall
8. Proxy
9. NAT
10. DMZ

1 to 5 --> `LAN`(Local Area network) Concepts

6 to 1 --> `WAN` (Wide Area network) Concepts

### Networking Concepts


# Local Area Network (LAN) Concepts

| Concept | Full Form | Example (School Analogy) | Definition |
|---|---|---|---|
| **LAN** | Local Area Network | School boundary | A network that connects devices within a limited geographical area. |
| **Students** | — | Devices | Computers, laptops, printers and other devices connected to a network. |
| **IP Address** | Internet Protocol Address | Roll number | A logical address used to identify a device on a network. |
| **MAC Address** | Media Access Control Address | Face of a student | A hardware address used to identify a network interface. |
| **Subnet** | Subnetwork | Different classes | A smaller logical division of a network. |
| **Switch** | — | Class leader | Connects devices within the same LAN and forwards data to the intended device. |
| **Router** | — | School warden | Connects different networks and forwards data between them. |
| **DHCP** | Dynamic Host Configuration Protocol | Admin office | Automatically assigns IP addresses to devices. |
| **DNS** | Domain Name System | Registrar office | Translates domain names into IP addresses. |



![alt text](image.png)

![alt text](image-1.png)


# Wide Area Network (WAN) Concepts

# Wide Area Network (WAN) Concepts

| Concept | Full Form | Example (School Analogy) | Definition |
|---|---|---|---|
| **WAN** | Wide Area Network | Different schools connected across cities | A network that connects devices or LANs over large geographical areas. |
| **Gateway** | — | Main security guard | A point through which traffic enters or leaves a network. |
| **Proxy** | — | Representative who communicates on behalf of students | An intermediary between users and external servers that forwards requests.The Gateway acts as a intermediary, keeping internal identities anonymous while handling external requests.|
| **NAT** | Network Address Translation | Replacing individual student identities with one common school identity | Translates private IP addresses into public IP addresses and vice versa. |
| **Firewall** | — | Security guard checking permissions | Monitors and controls incoming and outgoing network traffic based on security rules. |
| **DMZ** | Demilitarized Zone | School reception area | A separate network segment that hosts public-facing services while isolating the internal network. |
| **Caching** | — | Keeping frequently used books in the classroom instead of going to the library every time | Stores frequently accessed data temporarily so future requests can be served faster, reducing network traffic and response time. |

![alt text](image-2.png)

We need to see this video for Assessment, basic networking commands

https://www.youtube.com/watch?v=M-4eqf0bdYw


Ubuntu offers two packages that provide the ping command:
- iputils-ping — commonly used.
- inetutils-ping — an alternative.

## Install Linux Network Diagnostic Tools

```bash
apt update && apt install -y iputils-ping traceroute mtr-tiny curl wget dnsutils net-tools iproute2 netcat-openbsd tcpdump nmap
```

**Installed commands:** `ping`, `traceroute`, `mtr`, `curl`, `wget`, `dig`, `nslookup`, `netstat`, `ss`, `nc`, `tcpdump`, `nmap`, `ip route`.

# Linux Network Diagnostic Commands

## 1. Connectivity Testing

| Command | Description | Example |
|---|---|---|
| `ping` | Checks connectivity between two systems. | `ping google.com` |
| `traceroute` | Displays the network path packets take to reach a destination. | `traceroute google.com` |
| `mtr` | Combines ping and traceroute to monitor network connectivity and packet loss. | `mtr google.com` |

## 2. HTTP and File Transfer

| Command | Description | Example |
|---|---|---|
| `curl` | Transfers data and sends HTTP requests to URLs. | `curl https://google.com` |
| `wget` | Downloads files from the internet. | `wget https://example.com/file.txt` |

## 3. DNS Troubleshooting

| Command | Full Form | Description | Example |
|---|---|---|---|
| `dig` | Domain Information Groper | Queries DNS servers to retrieve DNS records. | `dig google.com` |
| `nslookup` | Name Server Lookup | Checks DNS resolution for a domain name. | `nslookup google.com` |

## 4. Network Connections and Port Monitoring

| Command | Full Form | Description | Example |
|---|---|---|---|
| `netstat` | Network Statistics | Displays network connections, routing tables and listening ports. | `netstat -tulnp` |
| `ss` | Socket Statistics | Displays network sockets and active connections. | `ss -tulnp` |
| `nc` | Netcat | Tests network connections and checks whether a port is reachable. | `nc -zv google.com 443` |

## 5. Packet Analysis

| Command | Full Form | Description | Example |
|---|---|---|---|
| `tcpdump` | TCP Packet Dump | Captures and analyses network packets. | `sudo tcpdump -i any` |

## 6. Network Scanning

| Command | Full Form | Description | Example |
|---|---|---|---|
| `nmap` | Network Mapper | Scans hosts and checks open ports and network services. | `nmap 192.168.1.1` |

## 7. Routing Information

| Command | Description | Example |
|---|---|---|
| `ip route` | Displays the system's IP routing table. | `ip route` |
| `ip route get` | Shows the route the system would use to reach a destination. | `ip route get 8.8.8.8` |

---

## Important Command Options

| Option | Meaning |
|---|---|
| `-c` | Specifies the number of packets for ping. |
| `-i` | Specifies a network interface. |
| `-t` | TCP connection or protocol option, depending on the command. |
| `-u` | UDP option, depending on the command. |
| `-l` | Often specifies listening sockets or a length, depending on the command. |
| `-n` | Displays numeric addresses instead of resolving names. |
| `-p` | Specifies a port or process, depending on the command. |
| `-v` | Verbose output. |
| `-z` | Scans for listening ports without sending application data (Netcat). |

## Practical Troubleshooting Examples

### 1. Check internet connectivity
```bash
ping -c 4 google.com
```

### 2. Check DNS resolution
```bash
dig google.com
nslookup google.com
```

### 3. Check open listening ports
```bash
ss -tulnp
```

### 4. Check network routes
```bash
ip route
```

### 5. Test whether HTTPS port 443 is reachable
```bash
nc -zv google.com 443
```

### 6. Capture network packets
```bash
sudo tcpdump -i any
```

### 7. Scan a host for open ports
```bash
nmap 192.168.1.1
```

### 8. Download a file
```bash
wget https://example.com/file.txt
```