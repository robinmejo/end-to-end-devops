# Java Keystore
---

# Create JKS Keystore

```cmd
keytool -genkey -alias test -keyalg RSA -keysize 2048 -keypass test123 -keystore mykeystore.jks -storepass test321 -sigalg SHA256withRSA -validity 360 -dname "CN=localhost, OU=IT, O=DG, L=XYZ, ST=Karnataka,C=IN"
```
#### ➡️ What gets created?

`mykeystore.jks` contains a private key and a self-signed certificate containing its corresponding public key.

The alias `test` identifies this key entry.

## Self Sign

**Export Certificate**

```cmd
keytool -export -alias test -file selfsign.cer -keystore mykeystore.jks -storepass test321
```

#### ➡️ What happens?

You already have a `certificate` inside `mykeystore.jks`. This command exports its public certificate into a separate file called `selfsign.cer`.

It does not export the private key.

**Import Certificate**

```cmd
keytool -import -v -trustcacerts -alias servercert -file selfsign.cer -keystore mykeystore.jks -storepass test321 -keypass test123
```

- `-v`	-> Verbose output; displays more information.
- `-trustcacerts`	-> Allows the trusted CA certificates in the system's CA store to be considered when establishing trust.

`➡️ Important:`  

This imports the certificate as a separate trusted-certificate entry under servercert in the same keystore. It does not replace the original private-key entry test.

**View Certificate**

```cmd
keytool -list -v -keystore mykeystore.jks -storepass test321
```

## CA Certificate

**Generate CSR (Certificate Signing Request)**

```cmd
keytool -certreq -v -alias test -file D:\certs\request.csr -sigalg SHA256withRSA -keypass test123 -storepass test321 -keystore mykeystore.jks
```

- Send CSR to CA and you will receive three certificates:
  1. Server/SSL (Personal) Certificate => Import in identity store
  2. Intermediate Certificate => Import in trust store
  3. Root Certificate => Import in trust store

Demo CA authority - https://getacert.com/

Note - It will provide you server and root certificate only (No Intermediate Certificate)

**Import Root Certificate**

```cmd
keytool -import -v -trustcacerts -alias rootcacert -file getacert.cer -keystore mykeystore.jks -storepass test321
```

**To use a different keystore for trust store (like mytrustkeystore.jks)**

```cmd
keytool -import -v -trustcacerts -alias intercert -file inter.cer -keystore mytrustkeystore.jks -storepass test321
```

**Import Intermediate Certificate**

```cmd
keytool -import -v -trustcacerts -alias intercert -file inter.cer -keystore mykeystore.jks -storepass test321
```

**If you are going to use a different keystore for trust like mentioned in the intermediate cert section (like mytrustkeystore.jks), then import intermediate certificate as well in same truststore**

```cmd
keytool -import -v -trustcacerts -alias intercert -file inter.cer -keystore mytrustkeystore.jks -storepass test321
```

**Import Server (Personal) Certificate**

```cmd
keytool -import -v -alias test -file localhost-2024-08-22-050449.cer -keystore mykeystore.jks -keypass test123 -storepass test321
```

**Delete**

```cmd
keytool -delete -alias rootcacert -keystore mykeystore.jks -storepass test321
```

pksc12 is similiar like this only file name will change from jks to pkcs12