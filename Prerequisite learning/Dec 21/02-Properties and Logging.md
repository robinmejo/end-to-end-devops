https://lex.infosysapps.com/web/en/app/toc/lex_auth_014485080218394624903/overview

# Java Properties and Logging

## 1. What is Logging?

Logging is the process of recording application events, errors, warnings and debugging information during application execution.

It helps developers monitor application behaviour, troubleshoot issues and identify the root cause of failures.

Instead of using `System.out.println()`, we generally use a Logging Framework.

### Why do we need Logging?

1. **Debugging:** Identify and troubleshoot application issues.
2. **Monitoring:** Monitor application execution and behaviour.
3. **Error Tracking:** Capture exceptions and failures.
4. **Auditing:** Maintain records of important application activities.
5. **Production Support:** Investigate issues without attaching a debugger.

### Example

```java
public class Main {

    public static void main(String[] args) {

        System.out.println("Application started");

        try {
            int result = 10 / 0;
        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
        }
    }
}
```

Using `System.out.println()` is not ideal for production applications because it does not provide structured logging levels, configurable destinations or standard logging management.

---

# 2. Logging Levels

Logging frameworks provide different levels to classify messages based on their severity.

| Level | Description | Usage |
|---|---|---|
| TRACE | Very detailed information | Detailed execution flow |
| DEBUG | Debugging information | Variable values, method execution |
| INFO | General application information | Application startup, successful operations |
| WARN | Potential problems | Deprecated API, retry attempts |
| ERROR | Application errors | Exceptions, failed operations |
| FATAL | Critical failures | Application-level critical failures (framework-specific) |

**Note:** FATAL is not a standard level in SLF4J or Logback. Log4j2 supports FATAL.

### Example

```java
log.trace("Entering method");

log.debug("User ID: {}", userId);

log.info("Application started successfully");

log.warn("Database response is slow");

log.error("Unable to process request");
```

### Logging Level Hierarchy

```text
TRACE
  |
DEBUG
  |
INFO
  |
WARN
  |
ERROR
  |
OFF
```

If the configured level is INFO, DEBUG and TRACE messages are not logged.

---

# 3. What is a Logging Framework?

A logging framework provides APIs and implementations to generate, format, filter and store application logs.

Popular Java logging frameworks:

1. Log4j2
2. Logback
3. Java Util Logging (JUL)

### SLF4J

SLF4J stands for Simple Logging Facade for Java.

It provides a common logging API that allows applications to work with different logging implementations.

For example:

- SLF4J – Logging facade/API.
- Logback – Logging implementation.
- Log4j2 – Another logging implementation.

### Example using SLF4J

```java
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UserService {

    private static final Logger log =
            LoggerFactory.getLogger(UserService.class);

    public void createUser() {

        log.info("Creating user");

        try {
            // Business logic
            log.debug("Validating user details");

        } catch (Exception e) {
            log.error("Error while creating user", e);
        }
    }
}
```

**Important:** Pass the exception object to the logger to capture its stack trace.

---

# 4. What is a Properties File?

A properties file is a configuration file used to store application configuration in key-value pairs.

It generally uses the `.properties` extension.

It helps separate configuration from application source code.

### Example: config.properties

```properties
# Database configuration
db.url=jdbc:mysql://localhost:3306/mydb
db.username=root
db.password=password123

# Application configuration
app.name=EmployeeManagement
app.version=1.0

# Server configuration
server.port=8080
```

### Reading Properties File in Java

Java provides the `java.util.Properties` class to read and manage properties.

```java
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Main {

    public static void main(String[] args) {

        Properties properties = new Properties();

        try (FileInputStream fis =
                     new FileInputStream("config.properties")) {

            properties.load(fis);

            String appName = properties.getProperty("app.name");
            String version = properties.getProperty("app.version");

            System.out.println(appName);
            System.out.println(version);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
```

### Important Properties Methods

| Method | Purpose |
|---|---|
| load() | Loads properties from a stream |
| getProperty() | Retrieves a property value |
| setProperty() | Adds or updates a property |
| containsKey() | Checks whether a key exists |
| propertyNames() | Returns property names |
| store() | Writes properties to an output stream |

### Example: Setting Properties

```java
Properties properties = new Properties();

properties.setProperty("username", "robin");
properties.setProperty("environment", "development");

System.out.println(properties.getProperty("username"));
```

---

# 5. Difference Between config.properties and application.properties

Both are properties files, but they are commonly used for different purposes.

| config.properties | application.properties |
|---|---|
| Custom configuration file | Spring Boot standard configuration file |
| Requires manual loading or custom configuration | Automatically loaded by Spring Boot |
| Used for application-specific settings | Used for Spring Boot and application settings |
| Can have any name | Standard filename recognized by Spring Boot |

### Example: config.properties

```properties
app.name=EmployeeManagement
app.environment=development
```

We can load it using:

```java
Properties properties = new Properties();

properties.load(
    new FileInputStream("config.properties")
);
```

### Example: application.properties

```properties
server.port=8081

spring.application.name=EmployeeManagement

spring.datasource.url=jdbc:mysql://localhost:3306/employee_db
spring.datasource.username=root
spring.datasource.password=password123
```

Spring Boot automatically reads `application.properties` from its standard configuration locations.

We can access custom properties using `@Value`.

```java
@Component
public class AppConfig {

    @Value("${app.name}")
    private String appName;

}
```

---

# 6. What is Logback?

Logback is a Java logging framework and is the default logging implementation in typical Spring Boot applications using `spring-boot-starter-logging`.

It supports:
- Different logging levels.
- Console logging.
- File logging.
- Rolling file logging.
- Custom log formats.

### Example: application.properties

```properties
logging.level.root=INFO

logging.level.com.example=DEBUG

logging.file.name=logs/application.log

logging.pattern.console=%d{yyyy-MM-dd HH:mm:ss} %-5level %logger{36} - %msg%n
```

### Explanation

| Property | Purpose |
|---|---|
| logging.level.root | Configures root logging level |
| logging.level.com.example | Configures package-specific logging level |
| logging.file.name | Specifies log file location |
| logging.pattern.console | Defines console log format |

### Example: logback-spring.xml

```xml
<configuration>

    <appender name="CONSOLE"
              class="ch.qos.logback.core.ConsoleAppender">

        <encoder>
            <pattern>
                %d{yyyy-MM-dd HH:mm:ss} %-5level %logger{36} - %msg%n
            </pattern>
        </encoder>

    </appender>

    <root level="INFO">
        <appender-ref ref="CONSOLE"/>
    </root>

</configuration>
```

---

# 7. Console Logging vs File Logging

| Console Logging | File Logging |
|---|---|
| Displays logs in terminal or console | Stores logs in files |
| Useful during development | Useful for production monitoring |
| Logs may disappear when console closes | Logs can be retained |
| Easy to view immediately | Useful for historical troubleshooting |

### Example

```properties
logging.file.name=logs/application.log
```

Spring Boot writes application logs to the configured file.

---

# 8. Logging in Spring Boot

Spring Boot provides logging support through its default logging starter.

By default, Spring Boot uses:
- SLF4J as the logging API.
- Logback as the logging implementation.

### Example

```java
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private static final Logger log =
            LoggerFactory.getLogger(EmployeeService.class);

    public void getEmployee() {

        log.info("Fetching employee details");

        try {

            log.debug("Executing employee query");

            // Business logic

        } catch (Exception e) {

            log.error("Error while fetching employee", e);
            throw e;
        }
    }
}
```

---

# 9. Logging Best Practices

1. Use appropriate logging levels.
2. Avoid using `System.out.println()` in production code.
3. Never log passwords, tokens or sensitive information.
4. Include meaningful messages.
5. Log exceptions with stack traces.
6. Avoid excessive DEBUG logging in production.
7. Configure log rotation to prevent unlimited log file growth.
8. Use centralized logging solutions for distributed applications.
9. Avoid logging the same exception repeatedly at multiple layers without adding useful context.

---

# 10. Linux Commands for Log Files

When deploying Java applications in Linux, logs can be inspected using standard Linux commands.

### Display complete log file

```bash
cat application.log
```

### Display the last 10 lines

```bash
tail application.log
```

### Continuously monitor logs

```bash
tail -f application.log
```

### Search for ERROR messages

```bash
grep "ERROR" application.log
```

### Search without case sensitivity

```bash
grep -i "error" application.log
```

### Search for exceptions

```bash
grep -i "exception" application.log
```

### Display the last 50 lines

```bash
tail -n 50 application.log
```

### Search for ERROR and display line numbers

```bash
grep -in "ERROR" application.log
```

### Monitor application logs in real time

```bash
tail -f logs/application.log
```

---

# 11. Interview Questions and Answers

## Q1. What is Logging?

**Answer:**

Logging is the process of recording application events, warnings, errors and debugging information during application execution.

It helps developers monitor application behaviour, troubleshoot issues and identify the root cause of failures.

## Q2. Why do we use Logging instead of System.out.println()?

**Answer:**

System.out.println() is mainly used for simple console output.

Logging frameworks provide different logging levels, configurable output destinations, timestamps, class names, exception stack traces and log rotation.

They are more suitable for enterprise applications and production environments.

## Q3. What is the difference between SLF4J and Logback?

**Answer:**

SLF4J is a logging facade that provides a common API for logging, whereas Logback is an actual logging implementation that processes and writes log messages.

We generally write application logging code using SLF4J and use Logback as the underlying implementation.

## Q4. What is a Properties file?

**Answer:**

A properties file is a configuration file that stores application settings in key-value pairs.

It helps separate configuration from application code, making it easier to modify settings without changing the source code.

For example, database URLs, usernames, server ports and application-specific settings can be maintained in properties files.

## Q5. What is the difference between config.properties and application.properties?

**Answer:**

config.properties is a custom properties file that we generally load manually or through custom configuration.

application.properties is the standard Spring Boot configuration file, which Spring Boot automatically loads during application startup.

## Q6. What are the different logging levels?

**Answer:**

The commonly used logging levels are TRACE, DEBUG, INFO, WARN and ERROR.

TRACE provides detailed execution information, DEBUG helps during debugging, INFO records normal application events, WARN indicates potential issues and ERROR records application failures.

## Q7. How do you enable DEBUG logging in Spring Boot?

**Answer:**

We can configure it in application.properties.

```properties
logging.level.root=DEBUG
```

We can also enable DEBUG logging for a specific package.

```properties
logging.level.com.example.service=DEBUG
```

## Q8. How do you store logs in a file in Spring Boot?

**Answer:**

We can configure the following property in application.properties.

```properties
logging.file.name=logs/application.log
```

Spring Boot will write application logs into the specified file.

## Q9. How do you troubleshoot application errors in Linux?

**Answer:**

I use Linux commands such as `tail`, `grep`, `cat` and `less` to inspect application log files.

For example:

```bash
tail -f application.log
```

This continuously displays new log entries.

To search for errors:

```bash
grep -i "error" application.log
```

## Q10. What is Log Rotation?

**Answer:**

Log rotation is the process of periodically archiving, compressing or deleting old log files and creating new ones.

It prevents log files from growing indefinitely and consuming excessive disk space.

---

# 12. Quick Revision

| Topic | Key Point |
|---|---|
| Logging | Recording application events |
| SLF4J | Logging facade/API |
| Logback | Logging implementation |
| Properties file | Key-value configuration |
| application.properties | Spring Boot configuration |
| config.properties | Custom configuration |
| INFO | General application information |
| DEBUG | Debugging information |
| ERROR | Application failures |
| logging.file.name | Configure log file |
| Log Rotation | Manage log file size and retention |
| tail -f | Monitor logs continuously |
| grep | Search log entries |

---

# 13. Practical Things to Remember

For a Java Full Stack interview, be prepared to explain:

1. Why logging is preferred over System.out.println().
2. SLF4J vs Logback.
3. Logging levels and their use cases.
4. How to configure logging in Spring Boot.
5. How to create and read a properties file in Core Java.
6. config.properties vs application.properties.
7. How to monitor application logs in Linux.
8. How to identify and troubleshoot exceptions using logs.

**Practical example:** If an API returns HTTP 500 in production, I would check the application logs using Linux commands, identify the exception and stack trace, trace the issue to the relevant service or repository layer, and troubleshoot the root cause.


# Java Full Stack – Properties and Logging Practical Interview Questions

## 1. Why is Logging preferred over System.out.println()?

**Interview Answer:**

In Java applications, logging is preferred over `System.out.println()` because logging frameworks provide better control over application logs.

Using logging, we can define different logging levels such as DEBUG, INFO, WARN and ERROR. We can also configure logs to be written into files or the console.

Logging frameworks provide timestamps, class names, exception stack traces and log rotation.

`System.out.println()` is mainly used for simple console output and does not provide these advanced features.

**Example:**

```java
private static final Logger log =
    LoggerFactory.getLogger(EmployeeService.class);

log.info("Fetching employee details");
log.error("Unable to fetch employee details", exception);
```

---

## 2. What is the difference between SLF4J and Logback?

**Interview Answer:**

SLF4J stands for Simple Logging Facade for Java. It provides a common logging API or abstraction that allows applications to work with different logging implementations.

Logback is an actual logging implementation that processes and writes log messages.

In Spring Boot, we generally use SLF4J in our application classes and Logback as the default logging implementation.

**Example:**

```java
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EmployeeService {

    private static final Logger log =
        LoggerFactory.getLogger(EmployeeService.class);

    public void getEmployee() {
        log.info("Fetching employee details");
    }
}
```

Here, SLF4J provides the logging API, and Logback handles the actual logging.

---

## 3. What are the different Logging Levels and their use cases?

**Interview Answer:**

Logging levels are used to categorize application messages based on their severity and importance.

The commonly used levels are:

1. TRACE – Very detailed information about application execution.
2. DEBUG – Used for debugging and checking variable values.
3. INFO – Used for general application information, such as application startup.
4. WARN – Indicates potential problems that do not necessarily stop execution.
5. ERROR – Indicates application errors or failures.

**Example:**

```java
log.trace("Entering employee method");

log.debug("Employee ID: {}", employeeId);

log.info("Employee created successfully");

log.warn("Database response is slow");

log.error("Failed to create employee", exception);
```

If we configure the logging level as INFO, DEBUG and TRACE messages will not be displayed.

---

## 4. How do you configure Logging in Spring Boot?

**Interview Answer:**

Spring Boot provides logging support by default through its logging starter.

Typically, Spring Boot uses SLF4J as the logging API and Logback as the logging implementation.

We can configure logging levels, log file locations and log patterns in `application.properties`.

**Example: application.properties**

```properties
# Root logging level
logging.level.root=INFO

# Package-specific logging level
logging.level.com.example=DEBUG

# Log file configuration
logging.file.name=logs/application.log

# Console logging pattern
logging.pattern.console=%d{yyyy-MM-dd HH:mm:ss} %-5level %logger{36} - %msg%n
```

We can then use SLF4J Logger in our service classes.

```java
@Service
public class EmployeeService {

    private static final Logger log =
        LoggerFactory.getLogger(EmployeeService.class);

    public void getEmployee() {

        log.info("Fetching employee details");

        try {
            // Business logic

        } catch (Exception e) {
            log.error("Error while fetching employee", e);
        }
    }
}
```

---

## 5. How do you create and read a Properties file in Core Java?

**Interview Answer:**

In Core Java, we use the `java.util.Properties` class to create, read and manage properties files.

A properties file stores configuration in key-value pairs.

We use `load()` to read properties, `getProperty()` to retrieve values and `setProperty()` to add or update values.

**Step 1: Create config.properties**

```properties
app.name=EmployeeManagement
app.version=1.0
db.username=root
db.url=jdbc:mysql://localhost:3306/employee_db
```

**Step 2: Read the properties file**

```java
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Main {

    public static void main(String[] args) {

        Properties properties = new Properties();

        try (FileInputStream fis =
                 new FileInputStream("config.properties")) {

            properties.load(fis);

            String appName =
                properties.getProperty("app.name");

            String version =
                properties.getProperty("app.version");

            System.out.println(appName);
            System.out.println(version);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
```

**Output:**

```text
EmployeeManagement
1.0
```

---

## 6. What is the difference between config.properties and application.properties?

**Interview Answer:**

Both are properties files used to store application configuration, but they are used differently.

`config.properties` is a custom configuration file. We generally need to load it manually using the Properties class or configure it through Spring.

`application.properties` is the standard Spring Boot configuration file. Spring Boot automatically loads it during application startup.

We use `application.properties` to configure server ports, database connections, logging levels and other Spring Boot settings.

**Example: config.properties**

```properties
app.name=EmployeeManagement
app.environment=development
```

We can read it using the Properties class.

**Example: application.properties**

```properties
server.port=8081
spring.application.name=EmployeeManagement

spring.datasource.url=jdbc:mysql://localhost:3306/employee_db
spring.datasource.username=root
```

We can access custom properties in Spring Boot using `@Value`.

```java
@Component
public class AppConfig {

    @Value("${app.name}")
    private String appName;
}
```

---

## 7. How do you monitor application logs in Linux?

**Interview Answer:**

In Linux, we use commands such as `tail`, `grep`, `cat` and `less` to monitor and troubleshoot application logs.

For example, if our Spring Boot application writes logs into `application.log`, we can use the following commands.

**Display the complete log file:**

```bash
cat application.log
```

**Display the last 10 lines:**

```bash
tail application.log
```

**Display the last 50 lines:**

```bash
tail -n 50 application.log
```

**Continuously monitor logs:**

```bash
tail -f application.log
```

**Search for ERROR messages:**

```bash
grep -i "error" application.log
```

**Search for exceptions:**

```bash
grep -i "exception" application.log
```

**Search for errors with line numbers:**

```bash
grep -in "error" application.log
```

These commands help us monitor application behaviour and identify errors in production environments.

---

## 8. How do you identify and troubleshoot exceptions using logs?

**Interview Answer:**

When an application encounters an exception, I first check the application logs to understand what went wrong.

I search for ERROR messages and exception stack traces using Linux commands such as `grep` and `tail`.

Then I analyse the exception type, error message and stack trace to identify the class and method where the issue occurred.

Based on the exception, I investigate the relevant application layer, such as Controller, Service or Repository.

I also verify database connectivity, application configuration and external service connectivity if required.

After identifying the root cause, I fix the issue, test the application and verify the logs again.

**Example:**

Suppose an API returns HTTP 500.

I execute:

```bash
grep -in "exception" application.log
```

Then I inspect the relevant log entries:

```bash
tail -n 100 application.log
```

If the logs show:

```text
java.sql.SQLException:
Connection refused
```

I investigate database availability, connection URL, port and database configuration.

---

**Practical interview tip:** Always explain the concept, mention the Java class or Linux command you use, and give one real-world example. This demonstrates practical knowledge rather than just theoretical understanding.