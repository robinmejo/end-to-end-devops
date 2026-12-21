# 🔐 What is OpenSSL?

**OpenSSL** is an open-source cryptographic toolkit and library used for SSL/TLS, certificate management, encryption and decryption.

## 🚀 Main Uses

1. 🔑 **Generate private and public keys**
2. 📄 **Create Certificate Signing Requests (CSR)**
3. 🛡️ **Generate self-signed certificates**
4. 🔄 **Convert certificate formats** (PEM, DER, PKCS12)
5. ✅ **Verify certificates**
6. 🔒 **Encrypt and decrypt data**
7. 🌐 **Test SSL/TLS connections**

## 💻 Common Commands

```bash
# 🔍 Check OpenSSL version
openssl version

# 🔑 Generate private key
openssl genrsa -out private.key 2048

# 📄 Generate CSR
openssl req -new -key private.key -out request.csr

# 🛡️ Generate self-signed certificate
openssl req -x509 -new -key private.key -out certificate.crt -days 365

# 👀 View certificate details
openssl x509 -in certificate.crt -text -noout

# ✅ Verify certificate
openssl verify certificate.crt
```

## 🧠 Remember

**OpenSSL = Cryptography + Certificates + SSL/TLS operations.**

![alt text](image.png)

When u create `keys` with the help of `openSSL`

- We dont need any `keystore` important !!!
- Also we `dont need` any `password` to open like others

- instead of keystore it will be a text file, but content will be on a `binary` format. so we can open with notepad.

# 🔐 What is a .PEM file?

**PEM (Privacy-Enhanced Mail)** is a Base64-encoded format used to store cryptographic data such as certificates, public keys and private keys.

### 📄 What can a PEM file contain?

- 🔑 Private Key
- 🔓 Public Key
- 📜 SSL/TLS Certificate
- 📋 Certificate Chain

### 💻 Example

A PEM certificate looks like this:

```text
-----BEGIN CERTIFICATE-----
MIID...
-----END CERTIFICATE-----
```

A PEM private key looks like this:

```text
-----BEGIN PRIVATE KEY-----
MIIE...
-----END PRIVATE KEY-----
```

### 🚀 Common Uses

- HTTPS / SSL certificates
- AWS EC2 SSH keys
- Server authentication
- Secure communication
- Certificate management using OpenSSL

### 🧠 Remember

**PEM = A text-based format for storing certificates and cryptographic keys.**

**Note:** A `.pem` extension alone does not tell you whether the file contains a certificate or a private key. Check its BEGIN/END labels.

![alt text](image-1.png)

`.der` is legacy one

- OPENSSL `doesnt care` about any `extensions` , it is only for humans clarity
- it will care about only the content inside the file

https://slproweb.com/products/Win32OpenSSL.html?utm_source=chatgpt.com

Use the above url for installation of open SSL, but in my docker alreay ssl is there so not installing again 

# 🔐 OpenSSL Installation Check

| Command | Purpose |
|---|---|
| `openssl version` | Displays OpenSSL version. |
| `which openssl` | Shows OpenSSL executable location. |
| `rpm -qa \| grep openssl` | Checks installed OpenSSL packages (RPM-based Linux). |
| `dnf list installed openssl` | Checks installed OpenSSL package (DNF-based Linux). |
| `dpkg -l \| grep openssl` | Checks installed OpenSSL packages (Ubuntu/Debian). |
| `apt show openssl` | Displays OpenSSL package details. |

## 🐧 Why did rpm and dnf fail?

Your Docker container runs **Ubuntu**, which uses APT/DPKG, not RPM/DNF.

| Distribution | Package Manager |
|---|---|
| Ubuntu / Debian | APT / DPKG |
| RHEL / CentOS | YUM / RPM |
| Fedora | DNF / RPM |

**Remember:** Always use the package manager supported by your Linux distribution.

![alt text](image-2.png)

![alt text](image-3.png)

``` bash
openssl s_client -connect google.com:443
```
To check SSL Handshake we use this mostly

if `verify return code is : 0 (ok)` is there in output means linux is able to connect and make proper handshake

`443` - `https`

![alt text](image-4.png)

![alt text](image-5.png)

![alt text](image-6.png)

![alt text](image-7.png)

![alt text](image-8.png)



