
# Oracle Wallet

## Create Wallet

**Password protected with autologin**

```cmd
orapki wallet create -wallet mywallet -auto_login -pwd mywalletpassword123
```

**Password protected**

```cmd
orapki wallet create -wallet mywallet -pwd mywallerpassword123
```

**No password**

```cmd
orapki wallet create -wallet mywallet -auto_login_only
```

---

## Self Sign Certificate

**Add Self-Sign Certificate to Wallet**

```cmd
orapki wallet add -wallet mywallet -self_signed -dn "CN=localhost" -keysize 2048 -sign_alg sha256 -validity 365 -pwd mywalletpassword123
```

**List Certificates**

```cmd
orapki wallet display -wallet mywallet -pwd mywalletpassword123
```

---

## CA Certificates

**Add a Certificate Signing Request (CSR) to the wallet**

```cmd
orapki wallet add -wallet mywallet -dn 'CN=localhost,OU=IT,O=Digitalk,L=Bangaluru,ST=Karnataka,C=IN' -keysize 2048 -pwd mywalletpassword123
```

**Export the CSR for the CA to sign and return.**

```cmd
orapki wallet export -wallet mywallet -dn 'CN=localhost,OU=IT,O=Digitalk,L=Bangaluru,ST=Karnataka,C=IN' -request digitalk.csr
```

---

## Import CA Certificates

**Import Root Certificate**

```cmd
orapki wallet add -wallet mywallet -trusted_cert -cert getacert.cer -pwd mywalletpassword123
```

**Import Intermediate Certificate**

```cmd
orapki wallet add -wallet mywallet -trusted_cert -cert intermediate.cert -pwd mywalletpassword123
```

**Import Server (SSL or Personal Certificate) Certificate**

```cmd
orapki wallet add -wallet mywallet -user_cert -cert localhost-2024-08-22-081229.cer -pwd mywalletpassword123
```