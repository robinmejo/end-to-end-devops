# Cipher Suite 🔐

A **cipher suite** is a set of security algorithms used by TLS to secure communication between a browser and a server.

It defines how the connection will:
1. Authenticate the server.
2. Establish encryption keys.
3. Encrypt and protect data.

## Example

```text
TLS_AES_128_GCM_SHA256
```

| Part | Meaning |
|---|---|
| TLS | Security protocol |
| AES_128 | Encryption algorithm using a 128-bit key |
| GCM | Galois/Counter Mode – provides authenticated encryption (confidentiality and integrity) |
| SHA256 | Hash algorithm|

## How It Works

When your browser connects to a website:

1. Browser sends supported cipher suites to the server.
2. Server selects a cipher suite supported by both.
3. Both use the selected algorithms to secure communication.
4. Encrypted data transfer begins.

**Remember:** A cipher suite is like a security package containing the algorithms needed to protect data during TLS communication.

`read it`, little bit vast, these are the algorithms in `cipher suite`

![alt text](image.png)

![alt text](image-1.png)

![alt text](image-2.png)