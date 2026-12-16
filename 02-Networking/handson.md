# Linux Networking – Hands-on Lab Solutions

## 1. Ping – Check Network Connectivity

```bash
# Check Google connectivity
ping google.com

# Send only 5 packets
ping -c 5 google.com

# Ping using IP address
ping 8.8.8.8

# Test invalid domain
ping invaliddomain123.com
```

## 2. nslookup – DNS Lookup

```bash
# Find Google's IP address
nslookup google.com

# Find GitHub's IP address
nslookup github.com

# Query using Google's DNS server
nslookup google.com 8.8.8.8
```

## 3. dig – DNS Information

```bash
# Get DNS information
dig google.com

# Display only IP address
dig google.com +short

# Find Gmail MX records
dig gmail.com MX

# Find GitHub name servers
dig github.com NS
```

## 4. traceroute – Trace Network Route

```bash
# Trace route to Google
traceroute google.com

# Trace route to GitHub
traceroute github.com

# Limit maximum hops to 5
traceroute -m 5 google.com
```

## 5. netstat – Network Connections

```bash
# Display listening TCP and UDP ports
netstat -tuln

# Display all network connections
netstat -an

# Display processes and port numbers
netstat -tulnp

# Display routing table
netstat -r
```

## 6. ss – Socket Statistics

```bash
# Display listening TCP and UDP ports
ss -tuln

# Display TCP and UDP connections
ss -tun

# Display listening TCP ports
ss -ltn

# Display processes using network ports
ss -tulnp
```

## 7. nmap – Network Scanning

```bash
# Scan localhost
nmap localhost

# Scan loopback IP
nmap 127.0.0.1

# Scan specific ports
nmap -p 22,80,443 localhost

# Detect service versions
nmap -sV localhost
```

## 8. Install All Networking Tools

```bash
apt update

apt install -y iputils-ping dnsutils traceroute net-tools iproute2 nmap
```

## 9. Important Command Differences

| Command | Purpose |
|---|---|
| ping | Checks network connectivity |
| nslookup | Finds IP address using DNS |
| dig | Retrieves detailed DNS records |
| traceroute | Tracks network path |
| netstat | Displays network connections |
| ss | Displays socket information |
| nmap | Scans hosts and network ports |

## 10. Expected Results

| Command | Expected Output |
|---|---|
| ping google.com | Reply packets |
| nslookup google.com | IP address |
| dig google.com +short | IP address |
| traceroute google.com | Network hops |
| netstat -tuln | Listening ports |
| ss -tuln | Listening sockets |
| nmap localhost | Open ports |

**Note:** Results depend on your network, firewall and Docker configuration. An empty port list or filtered traceroute does not necessarily mean a problem.