# Apache SSL Configuration

## 1. Self-Signed Certificate – Global Level

### Step 1: Install Tools

```bash
sudo yum install -y openssl mod_ssl
```

### Step 2: Validate SSL Module

```bash
httpd -M | grep ssl
```

### Step 3: Generate Self-Signed Certificate

```bash
sudo openssl req -x509 -nodes -days 365 -newkey rsa:2048 \
-keyout /etc/pki/tls/private/localhost.key \
-out /etc/pki/tls/certs/localhost.crt \
-subj "/C=US/ST=State/L=City/O=YourOrg/OU=IT/CN=localhost"
```

### Step 4: Validate Configuration

```bash
sudo apachectl configtest
```

### Step 5: Restart Apache

```bash
sudo systemctl restart httpd
```

### Step 6: Access Application

```text
https://ip_dns/digitalksystems/
```

---

## 2. Self-Signed Certificate – Virtual Host Level

### Step 1: Install Tools

```bash
sudo yum install -y openssl mod_ssl
```

### Step 2: Validate SSL Module

```bash
httpd -M | grep ssl
```

### Step 3: Create Directories for Certificates

```bash
sudo mkdir -p /etc/httpd/ssl
sudo chmod 700 /etc/httpd/ssl
sudo chown root:root /etc/httpd/ssl
```

### Step 4: Generate Self-Signed Certificates

**Site 1**

```bash
sudo openssl req -x509 -nodes -days 365 -newkey rsa:2048 \
-keyout /etc/httpd/ssl/site1.example.com.key \
-out /etc/httpd/ssl/site1.example.com.crt \
-subj "/C=US/ST=State/L=City/O=YourOrg/OU=IT/CN=site1.example.com"
```

**Site 2**

```bash
sudo openssl req -x509 -nodes -days 365 -newkey rsa:2048 \
-keyout /etc/httpd/ssl/site2.example.com.key \
-out /etc/httpd/ssl/site2.example.com.crt \
-subj "/C=US/ST=State/L=City/O=YourOrg/OU=IT/CN=site2.example.com"
```

### Step 5: Set Permissions

```bash
sudo su -

sudo chown -R apache:apache /etc/httpd/
sudo chmod -R 755 /etc/httpd/

sudo chmod 600 /etc/httpd/ssl/*.key
sudo chmod 644 /etc/httpd/ssl/*.crt
sudo chown apache:apache /etc/httpd/ssl/*
```

### Step 6: Edit Virtual Host Configuration

```bash
sudo vi /etc/httpd/conf.d/vhosts.conf
```

**HTTP Virtual Hosts – Port 80**

```apache
<VirtualHost *:80>
    ServerName site1.example.com
    DocumentRoot /var/www/site1.example.com/html

    <Directory /var/www/site1.example.com/html>
        Options Indexes FollowSymLinks
        AllowOverride All
        Require all granted
    </Directory>

    ErrorLog /var/log/httpd/site1_error.log
    CustomLog /var/log/httpd/site1_access.log combined
</VirtualHost>

<VirtualHost *:80>
    ServerName site2.example.com
    DocumentRoot /var/www/site2.example.com/html

    <Directory /var/www/site2.example.com/html>
        Options Indexes FollowSymLinks
        AllowOverride All
        Require all granted
    </Directory>

    ErrorLog /var/log/httpd/site2_error.log
    CustomLog /var/log/httpd/site2_access.log combined
</VirtualHost>
```

**HTTPS Virtual Hosts – Port 443**

```apache
<VirtualHost *:443>
    ServerName site1.example.com
    DocumentRoot /var/www/site1.example.com/html

    <Directory /var/www/site1.example.com/html>
        Options Indexes FollowSymLinks
        AllowOverride All
        Require all granted
    </Directory>

    SSLEngine on
    SSLCertificateFile /etc/httpd/ssl/site1.example.com.crt
    SSLCertificateKeyFile /etc/httpd/ssl/site1.example.com.key

    ErrorLog /var/log/httpd/site1_ssl_error.log
    CustomLog /var/log/httpd/site1_ssl_access.log combined
</VirtualHost>

<VirtualHost *:443>
    ServerName site2.example.com
    DocumentRoot /var/www/site2.example.com/html

    <Directory /var/www/site2.example.com/html>
        Options Indexes FollowSymLinks
        AllowOverride All
        Require all granted
    </Directory>

    SSLEngine on
    SSLCertificateFile /etc/httpd/ssl/site2.example.com.crt
    SSLCertificateKeyFile /etc/httpd/ssl/site2.example.com.key

    ErrorLog /var/log/httpd/site2_ssl_error.log
    CustomLog /var/log/httpd/site2_ssl_access.log combined
</VirtualHost>
```

Set configuration file permissions:

```bash
sudo chown apache:apache /etc/httpd/conf.d/vhosts.conf
sudo chmod 755 /etc/httpd/conf.d/vhosts.conf
```

### Step 7: Restart Apache

```bash
sudo systemctl restart httpd
```

### Step 8: Update Local Hosts File

Windows hosts file location:

```text
C:\Windows\System32\drivers\etc\hosts
```

Add the public IP accordingly:

```text
43.206.160.77 site1.example.com
43.206.160.77 site2.example.com
```

### Step 9: Access Websites

```text
https://site1.example.com
https://site2.example.com
```

---

## 3. CA-Signed Certificate Configuration

### Step 1: Install and Enable mod_ssl

```bash
sudo yum install -y mod_ssl
```

This automatically creates:

```text
/etc/httpd/conf.d/ssl.conf
```

**Note:** Do not restart Apache at this stage because it may look for the default certificate and key (`localhost.crt` and `localhost.key`).

### Step 2: Generate Private Key and CSR

Create SSL directory:

```bash
sudo mkdir -p /etc/ssl/private
cd /etc/ssl/private
```

Generate Private Key:

```bash
sudo openssl genrsa -out server.key 2048
```

Generate CSR:

```bash
sudo openssl req -new -key server.key -out server.csr
```

**Output:**

| File | Purpose |
|---|---|
| `server.key` | Private Key |
| `server.csr` | Certificate Signing Request |

Set permissions:

```bash
sudo chown -R apache:apache /etc/ssl
sudo chmod -R 755 /etc/ssl
```

### Step 3: Submit CSR to CA

Submit `server.csr` to your Certificate Authority (CA).

Example:

https://getacert.com/

The CA provides:

- `server.crt` – Signed certificate.
- `ca_bundle.crt` – Intermediate certificate chain.

### Step 4: Combine Certificate Chain

```bash
cat /etc/ssl/certs/server.crt /etc/ssl/certs/ca_bundle.crt > /etc/ssl/certs/fullchain.crt
```

Copy certificates to `/etc/ssl/private`.

Set permissions:

```bash
sudo chown -R apache:apache /etc/ssl/private/*
sudo chmod -R 755 /etc/ssl/private/*
```

### Step 5: Edit Global SSL Configuration

```bash
sudo vi /etc/httpd/conf.d/ssl.conf
```

Find and modify/add these directives (keep only one active set):

```apache
SSLCertificateFile /etc/ssl/private/server.crt

SSLCertificateKeyFile /etc/ssl/private/server.key

SSLCertificateChainFile /etc/ssl/private/fullchain.crt
```

Comment out the default certificate and key (`localhost.crt` and `localhost.key`).

### Step 6: Validate Apache Configuration

```bash
sudo apachectl configtest
```

OR

```bash
sudo httpd -t
```

Restart Apache:

```bash
sudo systemctl restart httpd
```

### Step 7: Verify Certificate

Open in browser:

```text
https://ip_dns/digitalksystems
```

Check certificate details from the CA.

---

## Important SSL Concepts

| Term | Meaning |
|---|---|
| SSL/TLS | Secures communication between client and server |
| Private Key | Secret key used by the server |
| CSR | Request submitted to CA for certificate issuance |
| CA | Certificate Authority |
| CRT | SSL certificate |
| Self-Signed Certificate | Certificate signed by its own private key |
| CA-Signed Certificate | Certificate issued by a trusted Certificate Authority |
| mod_ssl | Apache module that enables SSL/TLS |

## Important Ports

- HTTP – `80`
- HTTPS – `443`