# TLS Handshake & Certificate Verification

1. **Client Hello:** Browser sends an HTTPS request to the server.
2. **Server Hello:** Server responds and sends its TLS certificate.
3. **Certificate Verification:** Browser checks:
   - Is it issued by a trusted Certificate Authority (CA)?
   - Is it valid and not expired?
   - Does it match the website domain?
4. **Key Exchange:** Browser and server establish shared encryption keys.
5. **Secure Connection:** TLS handshake completes and a secure connection is established.
6. **Data Transfer:** Encrypted data transfer begins.

### TLS Handshake Diagram

```text
       BROWSER (CLIENT)              SERVER
              |                         |
              |------ Client Hello ---->|
              |                         |
              |<----- Server Hello -----|
              |<----- TLS Certificate --|
              |                         |
              |  Verify Certificate     |
              |  (CA, Validity, Domain) |
              |                         |
              |<---- Key Exchange ----->|
              |                         |
              |  Secure Connection      |
              |                         |
              |<==== Encrypted Data ===>|
```

**Remember:** TLS Handshake = Certificate Verification + Key Exchange + Secure Connection.

![alt text](<TLS Handshake_ Google HTTPS Example.png>)


![alt text](<TLS Handshake Step-by-Step Infographic.png>)

if needed more info see below image also

![alt text](image-4.png)

`Important` this is 

- `Asymmetric` for initial handshake and to create `session key`

- `Symetric` for further data encryption throughout the session.

# Certificate Chain (TLS)

A Certificate Chain is a sequence of digital certificates used to verify a website's identity.

### Certificate Chain

1. **Root CA:** Top-level trusted Certificate Authority. Its certificate is trusted by the browser/OS.
2. **Intermediate CA:** Issued by the Root CA and used to issue website certificates.
3. **Server Certificate:** Issued by the Intermediate CA and installed on the web server.

### Diagram

```text
        Root CA
           |
           v
     Intermediate CA
           |
           v
     Server Certificate
           |
           v
       Website
```

### How it works

- Browser receives the server certificate.
- Browser checks the certificate chain.
- It verifies signatures and validity up to a trusted Root CA.
- If verification succeeds, the server's identity is trusted.

**Remember:** Root CA → Intermediate CA → Server Certificate.


![alt text](image-1.png)

#### How to open `certificate manager` ?

press 🪟 + r  
then 

```
certmgr.msc
```
Its a feature of our windows 

Other browsers use there `own certificate store`

