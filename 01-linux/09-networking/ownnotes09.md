Networking basics are very `Important`


IPaddress is used to provide unique address 

#### How it will look like ?

IPV4 | IPV6

Standard is `IPV4`

```
ipconfig
```
172.16.2.4

# How is an IP Address Generated? (172.16.2.4)

An IP address is a unique numerical address assigned to a device in a network.

## 1. IP Address Structure

Example:
```text
172.16.2.4
```

An IPv4 address consists of **4 octets**, separated by dots.

| Octet | Value |
|---|---:|
| 1st | 172 |
| 2nd | 16 |
| 3rd | 2 |
| 4th | 4 |

Each octet contains 8 bits and can have a value from 0 to 255.

Total = 32 bits (4 × 8).

## 2. How is an IP Address Assigned?

An IP address can be assigned in two ways:

- **Dynamic IP:** Automatically assigned by a DHCP server.
- **Static IP:** Manually configured by a network administrator.

## 3. Private IP Address Range

The IP address `172.16.2.4` belongs to the private IP address range.

Private IPv4 ranges:

| Class | Private IP Range |
|---|---|
| Class A | 10.0.0.0 – 10.255.255.255 |
| Class B | 172.16.0.0 – 172.31.255.255 |
| Class C | 192.168.0.0 – 192.168.255.255 |

## 4. How AWS Generates an IP Address


![alt text](image.png)

# AWS Network Structure

```text
AWS CLOUD
   |
   └── VPC (172.16.0.0/16)
          |
          └── Subnet (172.16.2.0/24)
                 |
                 └── EC2 Instance
                        |
                        └── Private IP: 172.16.2.4
```

- **AWS Cloud:** Overall cloud platform.
- **VPC:** Private network inside AWS.
- **Subnet:** Smaller network inside VPC.
- **EC2:** Virtual server.
- **Private IP:** Address assigned to EC2.

When you launch an EC2 instance:

1. Create a VPC.
2. Create a subnet (example: `172.16.2.0/24`).
3. Launch an EC2 instance in that subnet.
4. AWS assigns a private IP address from the available subnet IP addresses.

Example:
```text
VPC CIDR:       172.16.0.0/16
Subnet CIDR:    172.16.2.0/24
EC2 Private IP: 172.16.2.4
```

The `/16` and `/24` are called CIDR notation. They tell us how large the IP address range is.

AWS typically assigns the private IP automatically using its network configuration.

## 5. Linux Commands to Check IP Address

```bash
ip addr
```

```bash
ip a
```

```bash
hostname -I
```

**Remember:**
- IP address identifies a device in a network.
- DHCP automatically assigns IP addresses.
- Static IP is manually configured.
- AWS assigns private IP addresses to EC2 instances from their subnet range.
 
![alt text](image-1.png)

### Subet:

2 types of subnet 
- private --> Doesnt have access to internet
- public --> Have access to internet

### AWS Apartment Analogy

| AWS Component | Real-world Example |
|---|---|
| VPC | Entire apartment complex |
| Subnet | Individual building |
| EC2 | Apartment |
| Route Table | Security guard giving directions |
| Internet Gateway (IGW) | Main entrance gate |
| Internet | Outside world |

### Architecture

```text
                 INTERNET
                    |
                    |
             INTERNET GATEWAY
             (Main Entrance Gate)
                    |
                    |
               ROUTE TABLE
          0.0.0.0/0 → IGW
          (Security Guard)
                    |
                    |
              VPC (Apartment)
             172.16.0.0/16
                    |
             PUBLIC SUBNET
             172.16.2.0/24
                    |
                    |
                EC2 INSTANCE
                172.16.2.4
```

### How Internet Access Works

Suppose we execute this command inside EC2:

```bash
curl https://google.com
```

1. EC2 wants to communicate with Google.
2. Traffic checks the Route Table.
3. Route Table says `0.0.0.0/0 → Internet Gateway`.
4. Traffic goes through the Internet Gateway.
5. Internet Gateway allows communication using the EC2 public IPv4 address.
6. Request reaches Google.
7. Google's response comes back through the Internet Gateway to EC2.

### Important Route Table Entries

| Destination | Target | Meaning |
|---|---|---|
| 172.16.0.0/16 | Local | Communication inside VPC |
| 0.0.0.0/0 | Internet Gateway | Communication with external IPv4 destinations |

### Important Points

- VPC is the entire private network.
- Subnet divides the VPC into smaller networks.
- EC2 is the virtual server.
- Route Table decides where network traffic goes.
- Internet Gateway connects the VPC to the internet.
- Public IP is required for direct IPv4 internet communication through IGW.
- Security Group controls allowed inbound and outbound traffic.

**Remember:** A subnet becomes a Public Subnet when its associated Route Table has a route to an Internet Gateway.

# CIDR – Classless Inter-Domain Routing

- CIDR is used to allocate IP addresses and divide networks into smaller networks.
- It defines the network portion and host portion of an IP address.
- IPv4 address contains 32 bits (4 octets).

## CIDR Example

```text
192.168.1.0/24
```

- `192.168.1.0` – Network address
- `/24` – First 24 bits represent the network.
- Remaining 8 bits are used for hosts.

**Calculation:**

Total IP addresses = 2^(32 - prefix)

For `/24`:

2^8 = 256 IP addresses (254 usable in a typical network).

## Common CIDR Ranges

| CIDR | Total IPs | AWS usable IPs |
|---|---:|---:|
| /16 | 65,536 | 65,531 |
| /24 | 256 | 251 |
| /25 | 128 | 123 |
| /28 | 16 | 11 |

AWS reserves 5 IPv4 addresses in every subnet.

In a typical IPv4 /24 subnet:
- `.0` = Network address
- `.255` = Broadcast address
- `.1` to `.254` = Usable host addresses

That gives 254 usable addresses.

## AWS Example

```text
VPC CIDR:            172.16.0.0/16
Public Subnet:       172.16.2.0/24
Private Subnet:      172.16.3.0/24
Database Subnet:     172.16.4.0/24
EC2 Private IP:      172.16.2.4
```

- VPC `/16` – Large network.
- Subnet `/24` – Smaller network inside VPC.
- EC2 gets a private IP from its subnet.

**Remember:**
- Smaller prefix number = Larger IP range.
- Larger prefix number = Smaller IP range.
- CIDR helps divide networks and manage IP addresses.

# CIDR and IP Addresses

## Example: `192.168.1.0/24`

- `192.168.1.0` = Network address.
- `/24` = First 24 bits identify the network.
- Remaining 8 bits identify individual IP addresses (hosts).
- Total IP addresses = `2^8 = 256`.
- Usable host IPs = 254 (in a typical network).

## Three Important Terms

- **Network Address** → Identifies the network.
- **Host Address** → Identifies an individual device.
- **Broadcast Address** → Sends messages to all devices in that subnet.

## Example IP Range

| IP Address | Purpose |
|---|---|
| `192.168.1.0` | Network address |
| `192.168.1.1` – `192.168.1.254` | Host addresses |
| `192.168.1.255` | Broadcast address |

**Remember:** `/24` means 24 network bits and 8 host bits.  
Its like only host bits will vary


| Private IP range | Example company scenario | Example IP |
|---|---|---|
| `10.0.0.0/8` | Large company like Infosys with multiple offices, data centres and cloud networks | `10.10.1.5` |
| `172.16.0.0/12` | Enterprise like TCS with different departments and internal systems | `172.16.2.10` |
| `192.168.0.0/16` | Small office or startup network | `192.168.1.10` |

**Note:** These are illustrative examples, not actual company network configurations.


# Public Subnet vs Private Subnet

Imagine a company office:

## Public Subnet
- Like the office reception.
- Connected directly to the internet.
- Used for web servers.
- EC2 can have a public IP.

## Private Subnet
- Like the employees' work area.
- No direct internet connection through an Internet Gateway.
- Used for backend servers and databases.
- EC2 usually has only a private IP.

## Simple Diagram

```text
          INTERNET
              |
       Internet Gateway
              |
       ----------------
       |              |
  PUBLIC SUBNET  PRIVATE SUBNET
       |              |
   Web Server    Backend Server
                      |
                   Database
```
See the below image 👇 u will understand very clearly 

![alt text](<AWS Subnets Explained Clearly.png>)

# Network Ports

## What is a Port?
- A port is a logical communication endpoint used by applications and services.
- IP address identifies a device.
- Port number identifies a service running on that device.
- Port range: `0–65535`.

## Common Network Ports

| Port | Protocol | Usage |
|---:|---|---|
| 20, 21 | TCP | FTP |
| 22 | TCP | SSH |
| 23 | TCP | Telnet |
| 25 | TCP | SMTP |
| 53 | TCP/UDP | DNS |
| 80 | TCP | HTTP |
| 110 | TCP | POP3 |
| 143 | TCP | IMAP |
| 443 | TCP | HTTPS |
| 3306 | TCP | MySQL |
| 5432 | TCP | PostgreSQL |
| 8080 | TCP | Alternative HTTP |

## IP Address and Port Example

```text
192.168.1.10:443

192.168.1.10 = IP Address
443          = Port Number
```

## Linux Commands

```bash
# Show listening ports
ss -tuln

# Show TCP listening ports
ss -tln

# Show UDP listening ports
ss -uln

# Show processes using ports
ss -tulnp

# Check a specific port
nc -zv localhost 8080
```

## AWS Security Groups
- Port 22 → SSH
- Port 80 → HTTP
- Port 443 → HTTPS
- Port 3306 → MySQL
- Port 5432 → PostgreSQL

Security Groups act as virtual firewalls and control inbound and outbound traffic.


