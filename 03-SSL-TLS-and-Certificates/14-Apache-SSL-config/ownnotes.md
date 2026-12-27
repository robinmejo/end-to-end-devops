## SSL Configuration in Apache

SSL can be configured at two levels:

1. **Global Level** – Applies to the entire Apache server.
2. **Virtual Host Level** – Applies to a specific website.

## Document Root

```bash
/var/www/html/
```

## Important Ports

- HTTP – `80`
- HTTPS – `443`

## Mermaid Diagram

```mermaid
flowchart TD
    A[Apache Server] --> B[Global Level]
    A --> C[Virtual Host Level]
    A --> D[Document Root]
    D --> E["/var/www/html/"]
    A --> F[HTTP - 80]
    A --> G[HTTPS - 443]
```
![alt text](image.png)

![alt text](image-1.png)

![alt text](image-2.png)

![alt text](image-3.png)

For example, a company might use:
1. Apache to receive HTTPS requests.
2. WebLogic or JBoss to execute Java business logic.
3. Database to store application data.

See the practical.md file in same folder very important

