https://lex.infosysapps.com/web/en/app/toc/lex_auth_013248743724064768307/overview

# Java Exception Handling

Exception handling in Java is a mechanism used to handle runtime errors so that the normal flow of an application can continue wherever possible.

It helps prevent unexpected application failures and provides meaningful error messages.

## 1. What is an Exception?

An exception is an unwanted or unexpected event that occurs during program execution and interrupts the normal flow of the program.

### Example

```java
public class Main {

    public static void main(String[] args) {

        int a = 10;
        int b = 0;

        int result = a / b; // ArithmeticException

        System.out.println(result);
    }
}
```

**Output:**

```text
Exception in thread "main" java.lang.ArithmeticException: / by zero
```

### Exception Hierarchy

```text
                 Throwable
                    |
          ---------------------
          |                   |
       Error               Exception
                              |
                    --------------------
                    |                  |
            Checked Exception    RuntimeException
                                      |
                              Unchecked Exception
```

- **Throwable:** Parent class of all errors and exceptions.
- **Error:** Serious problems generally outside application recovery, such as OutOfMemoryError.
- **Exception:** Conditions that an application may handle.
- **Checked Exception:** Checked by the compiler.
- **Unchecked Exception:** Occurs at runtime and is not checked by the compiler.

### Checked Exception Examples

- IOException
- SQLException
- ClassNotFoundException
- FileNotFoundException

### Unchecked Exception Examples

- NullPointerException
- ArithmeticException
- ArrayIndexOutOfBoundsException
- NumberFormatException
- IllegalArgumentException

---

## 2. Exception Propagation

Exception propagation means an exception moves up the method call stack until a matching catch block handles it.

If a method does not handle an exception, it propagates to its calling method.

### Example

```java
class Main {

    static void method3() {
        int result = 10 / 0;
    }

    static void method2() {
        method3();
    }

    static void method1() {
        method2();
    }

    public static void main(String[] args) {

        try {
            method1();
        } catch (ArithmeticException e) {
            System.out.println("Exception handled in main");
        }
    }
}
```

**Output:**

```text
Exception handled in main
```

### How does propagation work?

```text
main()
  |
  | calls
  v
method1()
  |
  | calls
  v
method2()
  |
  | calls
  v
method3()
  |
  | Exception occurs
  v
method2() - Not handled
  |
  v
method1() - Not handled
  |
  v
main() - Exception handled
```

**Important points:**

- Exception propagates from child method to calling method.
- It continues until a matching catch block is found.
- If no method handles it, the exception reaches the thread's uncaught exception handler.
- An uncaught exception terminates the affected thread, not necessarily the entire JVM.

---

## 3. try-catch-finally

Java provides three important blocks for exception handling.

### try block

Contains code that may generate an exception.

### catch block

Handles the exception thrown from the try block.

### finally block

Executes when control leaves the try/catch structure, whether an exception occurs or not, except in certain abnormal termination situations.

### Example

```java
public class Main {

    public static void main(String[] args) {

        try {
            int result = 10 / 0;
            System.out.println(result);
        }
        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }
        finally {
            System.out.println("Finally block executed");
        }
    }
}
```

**Output:**

```text
Cannot divide by zero
Finally block executed
```

### Multiple catch blocks

We can use multiple catch blocks to handle different exceptions.

```java
try {

    int[] numbers = {10, 20, 30};

    System.out.println(numbers[5]);

}
catch (ArithmeticException e) {

    System.out.println("Arithmetic error");

}
catch (ArrayIndexOutOfBoundsException e) {

    System.out.println("Array index is invalid");

}
catch (Exception e) {

    System.out.println("General exception occurred");

}
```

**Important:** Specific exceptions should come before general exceptions.

### finally vs try-with-resources

For resources such as files, database connections and streams, prefer try-with-resources.

```java
try (FileInputStream file =
         new FileInputStream("test.txt")) {

    System.out.println(file.read());

}
catch (IOException e) {

    e.printStackTrace();

}
```

Java automatically closes the resource after the try block.

---

## 4. throw and throws

Both are used in exception handling, but their purposes are different.

### throw

The `throw` keyword is used to explicitly throw an exception.

```java
public class Main {

    static void validateAge(int age) {

        if (age < 18) {
            throw new IllegalArgumentException(
                "Age must be 18 or above"
            );
        }

        System.out.println("Eligible");
    }

    public static void main(String[] args) {

        validateAge(15);
    }
}
```

**Output:**

```text
Exception in thread "main" java.lang.IllegalArgumentException:
Age must be 18 or above
```

### throws

The `throws` keyword declares exceptions that a method may pass to its caller.

```java
import java.io.FileReader;
import java.io.IOException;

class Main {

    static void readFile() throws IOException {

        FileReader reader = new FileReader("test.txt");

        reader.close();
    }

    public static void main(String[] args) {

        try {
            readFile();
        }
        catch (IOException e) {
            System.out.println("Unable to read file");
        }
    }
}
```

### Difference between throw and throws

| throw | throws |
|---|---|
| Used to explicitly throw an exception | Used to declare possible exceptions |
| Used inside a method or block | Used in method declaration |
| Followed by an exception object | Followed by exception class names |
| Throws one exception object at a time | Can declare multiple exception types |

Example:

```java
throw new IOException("File not found");
```

```java
void readFile() throws IOException, SQLException {
    // Code
}
```

---

## 5. Custom Exception

A custom exception is a user-defined exception created to represent application-specific errors.

For example:
- Invalid account balance
- Insufficient bank balance
- Invalid employee ID
- User not found

### Creating a Custom Checked Exception

Extend the Exception class.

```java
class InsufficientBalanceException extends Exception {

    public InsufficientBalanceException(String message) {
        super(message);
    }
}
```

### Using Custom Exception

```java
class BankAccount {

    double balance = 1000;

    void withdraw(double amount)
            throws InsufficientBalanceException {

        if (amount > balance) {

            throw new InsufficientBalanceException(
                "Insufficient account balance"
            );

        }

        balance = balance - amount;

        System.out.println("Withdrawal successful");
    }
}

public class Main {

    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        try {
            account.withdraw(2000);
        }
        catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }
    }
}
```

**Output:**

```text
Insufficient account balance
```

### Custom Unchecked Exception

Extend RuntimeException instead of Exception.

```java
class InvalidAgeException extends RuntimeException {

    public InvalidAgeException(String message) {
        super(message);
    }
}
```

**Difference:**

| Checked Custom Exception | Unchecked Custom Exception |
|---|---|
| Extends Exception | Extends RuntimeException |
| Compiler requires handling or declaration | Compiler does not require handling or declaration |
| Used for recoverable conditions where callers should respond | Used for programming errors or invalid application state |

---

## 6. Exception Chaining

Exception chaining means wrapping one exception inside another exception while preserving the original cause.

It helps maintain the original error information when exceptions pass through different application layers.

### Example

```java
class UserService {

    void getUser() {

        try {

            int result = 10 / 0;

        }
        catch (ArithmeticException e) {

            throw new RuntimeException(
                "Unable to fetch user details", e
            );

        }
    }
}

public class Main {

    public static void main(String[] args) {

        UserService service = new UserService();

        try {

            service.getUser();

        }
        catch (RuntimeException e) {

            System.out.println(e.getMessage());

            System.out.println("Original cause: " + e.getCause());
        }
    }
}
```

**Output:**

```text
Unable to fetch user details
Original cause: java.lang.ArithmeticException: / by zero
```

### Why use Exception Chaining?

Imagine a layered application:

```text
Controller
    |
    v
Service
    |
    v
Repository
    |
    v
Database
```

Suppose the database throws SQLException.

The repository or service layer can wrap it in a more meaningful application exception while preserving the original SQLException as the cause.

Example:

```java
catch (SQLException e) {
    throw new UserServiceException(
        "Unable to retrieve user", e
    );
}
```

**Important methods:**

```java
e.getMessage();  // Returns exception message

e.getCause();    // Returns original cause

e.printStackTrace(); // Prints exception and stack trace
```

---

## 7. Assertions in Java

Assertions are used to test assumptions about the program during development.

They help identify programming errors by checking whether a condition is true.

Java provides the `assert` keyword.

### Syntax

```java
assert condition;
```

Or:

```java
assert condition : "Error message";
```

### Example

```java
public class Main {

    public static void main(String[] args) {

        int age = 15;

        assert age >= 18 : "Age must be 18 or above";

        System.out.println("Eligible");
    }
}
```

Assertions are disabled by default.

To enable assertions:

1. Using CMD / PowerShell
Suppose your compiled Java file is Main.class.

```java
javac Main.java
java -ea Main
```
- `javac Main.java` – compiles the Java program.
- `java -ea Main` – runs the program with assertions enabled.

Output:

```text
Exception in thread "main" java.lang.AssertionError:
Age must be 18 or above
```

### Without enabling assertions

```bash
java Main
```

Output:

```text
Eligible
```

The assertion is ignored because assertions are disabled.

### When to use Assertions?

- Checking assumptions during development.
- Validating internal program logic.
- Detecting unexpected states.
- Testing preconditions and postconditions.

### Assertions vs Exception Handling

| Assertions | Exception Handling |
|---|---|
| Used mainly to check programming assumptions | Used to handle exceptional application conditions |
| Disabled by default | Active normally |
| Enabled using `-ea` | No special JVM option needed |
| Uses AssertionError | Uses Exception and its subclasses |

**Important:** Do not use assertions for user input validation, business validation or other checks that must always execute. Use exceptions or normal validation logic instead.

---

## 8. Exception Handling Best Practices

### 1. Catch specific exceptions

Avoid catching general Exception unnecessarily.

```java
try {
    int result = 10 / 0;
}
catch (ArithmeticException e) {
    System.out.println("Arithmetic error");
}
```

### 2. Never swallow exceptions

Avoid empty catch blocks.

Bad practice:

```java
try {
    // Some logic
}
catch (Exception e) {

}
```

Good practice:

```java
try {
    // Some logic
}
catch (Exception e) {
    log.error("Error while processing request", e);
    throw e;
}
```

Only rethrow when the caller is expected to handle the failure.

### 3. Use meaningful exception messages

```java
throw new IllegalArgumentException(
    "Employee ID cannot be null"
);
```

### 4. Use custom exceptions when required

Create application-specific exceptions for meaningful business failures.

### 5. Use try-with-resources

Use it for files, streams and database resources that implement AutoCloseable.

### 6. Don't use exceptions for normal program flow

Bad practice:

```java
try {
    int number = Integer.parseInt(input);
}
catch (NumberFormatException e) {
    // Normal control flow
}
```

For expected input validation, validate the input before parsing where appropriate.

### 7. Log exceptions properly

Use SLF4J logging.

```java
log.error("Unable to process employee request", e);
```

Passing `e` logs the exception and its stack trace.

### 8. Don't expose sensitive information

Avoid exposing:
- Database passwords
- API keys
- Access tokens
- Internal server details

### 9. Don't catch Error unnecessarily

Errors such as OutOfMemoryError generally should not be handled as ordinary application exceptions.

### 10. Preserve the original exception

When wrapping exceptions, pass the original exception as the cause.

```java
throw new RuntimeException("Operation failed", e);
```

---

# 9. Spring Boot Exception Handling

Spring Boot provides centralized exception handling using `@RestControllerAdvice` and `@ExceptionHandler`.

### Example

```java
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<String> handleUserNotFound(
            UserNotFoundException ex) {

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(ex.getMessage());
    }
}
```

### Custom Exception

```java
public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException(String message) {
        super(message);
    }
}
```

### Service Layer

```java
@Service
public class UserService {

    public String getUser(int id) {

        if (id != 1) {
            throw new UserNotFoundException(
                "User not found with ID: " + id
            );
        }

        return "Robin";
    }
}
```

When the service throws `UserNotFoundException`, the global exception handler catches it and returns an HTTP 404 response.

**Benefits:**

- Centralized exception handling.
- Avoids duplicate try-catch blocks in controllers.
- Consistent API error responses.
- Easier maintenance.

---

# 10. Important Interview Questions

### Q1. What is exception handling?

Exception handling is a mechanism to handle runtime errors and maintain the normal flow of an application wherever possible.

### Q2. What is the difference between checked and unchecked exceptions?

Checked exceptions are checked at compile time, and the compiler requires them to be caught or declared. Unchecked exceptions are not subject to this requirement.

### Q3. What is exception propagation?

Exception propagation means an exception moves up the method call stack until a matching catch block handles it.

### Q4. What is the difference between throw and throws?

`throw` explicitly throws an exception, whereas `throws` declares exceptions that a method may pass to its caller.

### Q5. Can we have multiple catch blocks?

Yes. We can have multiple catch blocks to handle different exception types. Specific exceptions must come before general exceptions.

### Q6. Can we use try without catch?

Yes. A try block can be followed by finally without a catch block. Try-with-resources is also valid without catch or finally.

### Q7. Can finally execute without an exception?

Yes. The finally block normally executes whether an exception occurs or not.

### Q8. Can we create our own exception?

Yes. We can create custom checked exceptions by extending Exception and custom unchecked exceptions by extending RuntimeException.

### Q9. What is exception chaining?

Exception chaining means wrapping one exception inside another while preserving the original cause.

### Q10. What are assertions?

Assertions are used to check assumptions about program logic during development. They are disabled by default and can be enabled using the `-ea` JVM option.

### Q11. What happens if an exception is not handled?

It propagates up the call stack. If it remains unhandled, the affected thread terminates after its uncaught exception handler is invoked.

### Q12. Can we throw multiple exceptions using throws?

Yes.

```java
void process() throws IOException, SQLException {
    // Code
}
```

### Q13. What is the difference between final, finally and finalize?

| Keyword | Meaning |
|---|---|
| final | Restricts reassignment, overriding or inheritance depending on usage |
| finally | Block used for cleanup after try/catch |
| finalize() | Deprecated Object method historically associated with garbage collection |

---

# 11. Quick Revision

| Topic | Key Point |
|---|---|
| Exception | Unexpected event that interrupts normal program flow |
| Checked Exception | Compiler requires handling or declaration |
| Unchecked Exception | Runtime exception; no compiler handling requirement |
| try | Contains risky code |
| catch | Handles exceptions |
| finally | Cleanup code |
| throw | Explicitly throws an exception |
| throws | Declares possible exceptions |
| Custom Exception | User-defined exception |
| Exception Propagation | Exception moves up the call stack |
| Exception Chaining | Preserves original exception as the cause |
| Assertions | Checks programming assumptions |
| @RestControllerAdvice | Centralized Spring Boot exception handling |

**Final interview tip:** Be comfortable explaining the difference between `throw` and `throws`, checked and unchecked exceptions, exception propagation, custom exceptions, and Spring Boot's `@RestControllerAdvice`. These are particularly important Java interview topics.