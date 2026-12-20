# Create PKCS12 Keystore

```cmd
keytool -genkey -alias test -keyalg RSA -keysize 2048 -keypass test123 -storetype PKCS12 -keystore mykeystore.pkcs12 -storepass test123 -sigalg SHA256withRSA -validity 360 -dname "CN=localhost, OU=IT, O=DG, L=XYZ, ST=Karnataka,C=IN"
```

## View Certificates

```cmd
keytool -list -v -keystore mykeystore.pkcs12 -storepass test123
```

## Self Sign Certificate

```cmd
keytool -export -alias test -file selfsign.cer -keystore mykeystore.pkcs12 -storepass test123
```

## Import Certificate

```cmd
keytool -import -v -trustcacerts -alias servercert -file selfsign.cer -keystore mykeystore.pkcs12 -storepass test123 -keypass test123
```

## CA Certificate

**Generate CSR (Certificate Signing Request)**

```cmd
keytool -certreq -v -alias test -file request.csr -sigalg SHA256withRSA -keypass test123 -storepass test123 -storetype PKCS12 -keystore mykeystore.pkcs12
```

**Import Root Certificate (Example file: rootCA.cer)**

```cmd
keytool -import -v -trustcacerts -alias rootcacert -file getacert.cer -storetype PKCS12 -keystore mykeystore.pkcs12 -storepass test123
```

**Import Intermediate Certificate (Example file: inter.cer)**

```cmd
keytool -import -v -trustcacerts -alias intercert -file inter.cer -storetype PKCS12 -keystore mykeystore.jks -storepass test123
```

**Import Server Certificate (Example file: server.cer)**

```cmd
keytool -import -v -alias test -file localhost-2024-08-22-072327.cer -storetype PKCS12 -keystore mykeystore.pkcs12 -keypass test123 -storepass test123
```

**Delete Certificate**

```cmd
keytool -delete -alias rootcacert -keystore mykeystore.pkcs12 -storepass test123
```
