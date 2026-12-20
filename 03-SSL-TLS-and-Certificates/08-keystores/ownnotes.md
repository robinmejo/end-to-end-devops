# Keystore 🔐

A **Keystore** is a secure storage file used to store cryptographic keys and digital certificates.

## What Does It Store?
- Private Key
- Public Key
- Digital Certificate
- Certificate Chain

## Types of Keystore

| Type | Description |
|---|---|
| JKS | Java KeyStore format |
| PKCS12 (.p12/.pfx) | Standard format for storing keys and certificates |
| JCEKS | Java Cryptography Extension KeyStore |

## Keystore vs Truststore

| Keystore | Truststore |
|---|---|
| Stores your private key and identity certificate | Stores trusted CA certificates |
| Proves your application's identity | Verifies another party's identity |
| Used for authentication | Used for certificate validation |

## Useful Keytool Commands

```bash
# List certificates
keytool -list -v -keystore server.jks

# Generate key pair and self-signed certificate
keytool -genkeypair -alias myserver -keyalg RSA -keysize 2048 -keystore server.jks

# Import certificate
keytool -importcert -alias mycert -file certificate.crt -keystore server.jks
```

**Remember:**
- Keystore = Your identity and private key.
- Truststore = Certificates you trust.
- Keytool = Java utility to manage keys and certificates.


![alt text](image.png)

![alt text](image-1.png)

![alt text](image-2.png)

![alt text](image-3.png)


Identity Store and Truststore are roles/purposes, while Keystore is a storage mechanism.


       KEYSTORE / CERTIFICATE STORAGE
                    |
          Used for different purposes
                    |
          ----------------------
          |                    |
     IDENTITY STORE       TRUSTSTORE
          |                    |
     Own identity          Trusted identities
     Private key           CA certificates
     Own certificate       Peer certificates

     