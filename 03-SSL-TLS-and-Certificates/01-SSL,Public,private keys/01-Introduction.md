![alt text](image.png)

SSL is a complex topic so learn properly 

## Keys

![alt text](image-1.png)

![alt text](image-2.png)

![alt text](image-3.png)

Amazon apply new certificate and pay renewal fees , once they get new certificate they need to put it in the keystore , so that website will be secure 

# SSL (Secure Sockets Layer)

- SSL stands for **Secure Sockets Layer**.
- It is an old security protocol used to encrypt communication between a client (browser) and a server.
- It protects sensitive data from attackers.
- SSL is replaced by **TLS (Transport Layer Security)**, which is more secure.
- HTTPS uses TLS to secure communication.

### Example

```text
HTTP  → Not encrypted
HTTPS → Encrypted using TLS
```

### Important Terms

| Term | Meaning |
|---|---|
| SSL | Secure Sockets Layer |
| TLS | Transport Layer Security |
| HTTPS | Secure HTTP |
| CA | Certificate Authority |
| SSL Certificate | Digital certificate used to verify website identity |

**Default HTTPS Port:** 443

![alt text](image-4.png)

# Plaintext vs Ciphertext

- **Plaintext:** Original readable data.
- **Ciphertext:** Encrypted, unreadable data.
- **Encryption:** Converts plaintext into ciphertext.
- **Decryption:** Converts ciphertext back into plaintext.

### Example

```text
Plaintext  : Hello
     ↓ Encryption
Ciphertext : X7@kP9
     ↓ Decryption
Plaintext  : Hello
```


### Types of Encryption

1. **Symmetric:** Same key for encryption and decryption.
2. **Asymmetric:** Uses two keys – Public Key and Private Key.

# SSL vs TLS

- **SSL (Secure Sockets Layer):** Older protocol used to encrypt communication between client and server.
- **TLS (Transport Layer Security):** Modern, more secure replacement for SSL.

**Key Differences:**
- SSL is outdated and deprecated.
- TLS is currently used.
- TLS 1.2 and 1.3 are widely used.
- HTTPS uses TLS to secure communication.

**Remember:** TLS replaced SSL; both serve the purpose of securing communication.

# Public Key vs Private Key (Mailbox Analogy)

Imagine a mailbox:

- **Public Key:** Like the mailbox opening slot. Anyone can use it to put a letter inside.
- **Private Key:** Like the mailbox key. Only the owner has it and can open the mailbox to read the letters.

### How it works

```text
Sender:
Message → Encrypt using Public Key
              |
              v
         Ciphertext
              |
              v
Receiver:
Decrypt using Private Key
              |
              v
         Original Message
```

**Remember:**
- Public Key → Shared with everyone.
- Private Key → Kept secret by the owner.
- Public Key encrypts, Private Key decrypts (in this encryption scenario).