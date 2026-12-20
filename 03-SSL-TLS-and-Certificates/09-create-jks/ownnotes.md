# Create a Java Keystore (JKS) 🔐

**keytool** is a Java command-line utility used to create and manage keys and certificates.

## 1. Command

```bash
keytool -genkeypair \
-alias test \
-keyalg RSA \
-keysize 2048 \
-keystore mykeystore.jks \
-storepass test321 \
-validity 360 \
-dname "CN=localhost, OU=IT, O=DG, L=XYZ, ST=Karnataka, C=IN"
```

## 2. Important Parameters

![alt text](image.png)


# Create JKS Using Keytool

## Command (Windows CMD)

```cmd
keytool -genkey -alias test -keyalg RSA -keysize 2048 -keypass test123 -keystore mykeystore.jks -storepass test321 -sigalg SHA256withRSA -validity 360 -dname "CN=localhost, OU=IT, O=DG, L=XYZ, ST=Karnataka, C=IN"
```

## Parameters

| Parameter | Meaning |
|---|---|
| `-genkey` | Generates a key pair and self-signed certificate (older syntax) |
| `-alias test` | Key entry name |
| `-keyalg RSA` | Algorithm used to generate keys |
| `-keysize 2048` | Key size |
| `-keypass test123` | Private key password |
| `-keystore mykeystore.jks` | Keystore filename |
| `-storepass test321` | Keystore password |
| `-sigalg SHA256withRSA` | Certificate signature algorithm |
| `-validity 360` | Certificate validity in days |
| `-dname` | Certificate identity details |

## Warning: JKS vs PKCS12

JKS is a Java-specific keystore format. PKCS12 is an industry-standard format recommended for modern applications.

### Convert JKS to PKCS12

```cmd
keytool -importkeystore -srckeystore mykeystore.jks -destkeystore mykeystore.p12 -deststoretype PKCS12
```

**Remember:**
- JKS = Java KeyStore format.
- PKCS12 = Standard keystore format.
- `keytool` = Java utility to manage keystores and certificates.


## View Keystore and Certificate Details

**1. List all entries in the keystore**

```cmd
keytool -list -keystore mykeystore.jks
```

**2. View detailed certificate information**

```cmd
keytool -list -v -keystore mykeystore.jks
```

**3. View a specific certificate using alias**

```cmd
keytool -list -v -alias test -keystore mykeystore.jks
```

**4. Export certificate from keystore**

```cmd
keytool -exportcert -alias test -file certificate.crt -keystore mykeystore.jks
```

**5. View exported certificate**

```cmd
keytool -printcert -file certificate.crt
```

### Remember

| Command | Purpose |
|---|---|
| `-list` | Lists keystore entries |
| `-list -v` | Displays detailed information |
| `-alias` | Selects a specific entry |
| `-exportcert` | Exports a certificate |
| `-printcert` | Displays certificate details |


# Export and Import Self-Signed Certificate 🔐

## 1. Export Certificate

```cmd
keytool -exportcert -alias test -file certificate.crt -keystore mykeystore.jks
```

## 2. Import Certificate into Truststore

```cmd
keytool -importcert -alias test -file certificate.crt -keystore truststore.jks
```

When prompted, enter `yes` to trust the certificate.

## 3. Verify Imported Certificate

```cmd
keytool -list -v -keystore truststore.jks
```

## Flow

```text
mykeystore.jks
      |
   Export
      v
certificate.crt
      |
   Import
      v
truststore.jks
```

**Remember:**
- Export = Extract public certificate.
- Import = Add certificate to truststore.
- Truststore = Stores trusted certificates.
- Private key is NOT exported.



# Generate CSR (Certificate Signing Request) 🔐

**CSR** is a request sent to a Certificate Authority (CA) to get a CA-signed certificate.

## 1. Generate CSR

```cmd
keytool -certreq -alias test -file server.csr -keystore mykeystore.jks
```

## 2. What Happens?

1. Uses the existing private key from JKS.
2. Generates a CSR containing the public key and identity details.
3. Saves the request as `server.csr`.
4. Submit `server.csr` to the CA.
5. CA verifies the request and issues a signed certificate.

## 3. CSR Flow

```text
mykeystore.jks
      |
  Generate CSR
      |
      v
  server.csr
      |
   Submit to CA
      |
      v
 Certificate Authority
      |
  Issues Certificate
      |
      v
 CA-Signed Certificate
```

**Remember:**
- CSR = Certificate Signing Request.
- Public key goes into the CSR.
- Private key stays safely inside the keystore.
- CA signs and issues the certificate.

![alt text](image-2.png)

They will send u this from CA(certification authority)

![alt text](image-3.png)

![alt text](image-4.png)

![alt text](image-5.png)