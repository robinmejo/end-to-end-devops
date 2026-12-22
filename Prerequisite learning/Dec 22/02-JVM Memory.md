https://lex.infosysapps.com/web/en/app/toc/lex_auth_0131041542159892481037/overview

# JVM Memory Structure – Stack and Heap

## 1. What is JVM Memory?

JVM (Java Virtual Machine) manages memory automatically while executing Java applications.

When a Java program runs, JVM allocates memory for objects, method calls, local variables, and other runtime data.

The main runtime memory areas include:

1. Heap
2. Java Stack
3. Method Area (implemented using Metaspace in modern HotSpot JVMs)
4. PC Register
5. Native Method Stack

In this topic, we will focus mainly on **Stack and Heap memory**.

## 2. JVM Memory Structure

```text
              JVM MEMORY
                  |
       +----------+----------+
       |                     |
   HEAP MEMORY          STACK MEMORY
       |                     |
   Objects              Method Calls
   Instance Variables  Local Variables
   Arrays               References
       |                     |
   Shared by threads    Each thread has
                        its own stack
```

## 3. Stack Memory

Stack memory is used to store method execution information.

Each thread has its own stack.

Whenever a method is called, JVM creates a Stack Frame for that method.

A Stack Frame contains:

- Local variables
- Method parameters
- Object references
- Intermediate calculations and operand stack
- Method execution information

When a method finishes execution, its Stack Frame is removed from the stack.

### Example

```java
public class Main {

    public static void display() {
        int a = 10;
        int b = 20;

        int result = a + b;

        System.out.println(result);
    }

    public static void main(String[] args) {

        int x = 100;

        display();
    }
}
```

### How Stack Memory Works

When `main()` executes:

```text
STACK MEMORY

+----------------------+
| display() Frame      |
|                      |
| a = 10               |
| b = 20               |
| result = 30          |
+----------------------+
| main() Frame         |
|                      |
| args                 |
| x = 100              |
+----------------------+
```

**Execution flow:**

1. JVM starts the `main()` method and creates its stack frame.
2. `main()` calls `display()`.
3. JVM creates another stack frame for `display()`.
4. `display()` executes and prints `30`.
5. `display()` finishes, and its stack frame is removed.
6. `main()` continues execution.

**Important:** Stack frames are created per method invocation, not per class.

## 4. Heap Memory

Heap memory is the runtime memory area where Java objects and arrays are allocated.

Heap memory is shared among all threads in the JVM.

Objects created using the `new` keyword are generally allocated in the heap.

### Example

```java
class Employee {

    int id;
    String name;
}

public class Main {

    public static void main(String[] args) {

        Employee emp = new Employee();

        emp.id = 101;
        emp.name = "Robin";
    }
}
```

### How Heap Memory Works

```text
             STACK MEMORY
        +----------------------+
        | main() Frame         |
        |                      |
        | emp -----------------+------+
        +----------------------+      |
                                      |
                                      v
                               HEAP MEMORY
                         +----------------------+
                         | Employee Object      |
                         |                      |
                         | id = 101             |
                         | name = "Robin"       |
                         +----------------------+
```

**Explanation:**

1. `Employee emp` declares a reference variable in the `main()` stack frame.
2. `new Employee()` creates an Employee object in the heap.
3. `emp` stores a reference to that object.
4. `emp.id` and `emp.name` access the object's instance variables.

**Important:** The reference variable `emp` is stored in the stack frame, while the Employee object is stored in the heap.

## 5. Difference Between Stack and Heap

| Stack | Heap |
|---|---|
| Stores method execution frames. | Stores objects and arrays. |
| Each thread has its own stack. | Shared among threads. |
| Stores local variables and references in frames. | Stores object instance data. |
| Memory is managed through method calls and returns. | Memory is managed by garbage collection. |
| Usually faster to allocate and release. | Allocation and reclamation involve heap management. |
| Stack memory is limited per thread. | Heap is typically much larger. |
| Stack overflow can cause StackOverflowError. | Heap exhaustion can cause OutOfMemoryError. |

## 6. Visualizing JVM Memory Consumption

Let's understand how JVM uses Stack and Heap memory with a practical example.

### Example

```java
class Employee {

    int id;
    String name;
}

public class Main {

    public static void main(String[] args) {

        int age = 25;

        Employee emp1 = new Employee();

        emp1.id = 101;
        emp1.name = "Robin";

        Employee emp2 = new Employee();

        emp2.id = 102;
        emp2.name = "John";
    }
}
```

### Memory Visualization

```text
                  JVM MEMORY
                      |
          +-----------+-----------+
          |                       |
      STACK MEMORY            HEAP MEMORY
          |                       |
    +-------------+          +------------------+
    | main()      |          | Employee Object  |
    |             |          |                  |
    | age = 25    |          | id = 101         |
    |             |          | name = Robin     |
    | emp1 -------|--------->+------------------+
    |             |
    | emp2 -------|--------->+------------------+
    +-------------+          | Employee Object  |
                             |                  |
                             | id = 102         |
                             | name = John      |
                             +------------------+
```

**Explanation:**

- `age` is a local primitive variable stored in the stack frame.
- `emp1` and `emp2` are local reference variables stored in the stack frame.
- `new Employee()` creates two separate objects in the heap.
- Each object has its own `id` and `name` instance variables.

## 7. What Happens When an Object Is No Longer Referenced?

Java provides automatic memory management through Garbage Collection (GC).

When an object becomes unreachable, it becomes eligible for garbage collection.

### Example

```java
class Employee {
    int id;
}

public class Main {

    public static void main(String[] args) {

        Employee emp = new Employee();

        emp.id = 101;

        emp = null;
    }
}
```

### Before assigning null

```text
STACK                  HEAP

emp -----------------> Employee Object
                       id = 101
```

### After assigning null

```text
STACK                  HEAP

emp = null             Employee Object
                       id = 101
                       (Unreachable)
```

The Employee object is now eligible for garbage collection because no reachable reference points to it.

**Important:** Garbage collection is not necessarily immediate. JVM decides when to perform it.

## 8. What is StackOverflowError?

StackOverflowError occurs when a thread's stack cannot accommodate additional stack frames.

It commonly happens because of infinite recursion.

### Example

```java
public class Main {

    static void display() {

        display();

    }

    public static void main(String[] args) {

        display();

    }
}
```

**Output:**

```text
Exception in thread "main" java.lang.StackOverflowError
```

**Reason:** The method keeps calling itself, creating additional stack frames until the stack runs out of space.

## 9. What is OutOfMemoryError?

OutOfMemoryError occurs when the JVM cannot allocate more memory for an object or another required memory operation.

### Example

```java
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<int[]> list = new ArrayList<>();

        while (true) {

            list.add(new int[1000000]);

        }
    }
}
```

**Possible output:**

```text
java.lang.OutOfMemoryError: Java heap space
```

**Reason:** The application continuously creates arrays and retains references to them, so they cannot be garbage collected.

## 10. Important Interview Questions

**Q1. Where are objects stored in Java?**

Objects and arrays are generally allocated in heap memory.

**Q2. Where are local variables stored?**

Local variables are stored in the stack frame of the method invocation. For object references, the reference is stored there, not the referenced object.

**Q3. Is heap memory shared among threads?**

Yes. All threads in the same JVM share the heap.

**Q4. Does every thread have its own stack?**

Yes. Each thread has its own Java stack.

**Q5. What happens when a method completes execution?**

Its stack frame is removed from the thread's stack.

**Q6. What is the difference between StackOverflowError and OutOfMemoryError?**

- StackOverflowError: Thread stack cannot accommodate more frames.
- OutOfMemoryError: JVM cannot allocate required memory.

**Q7. Who manages heap memory?**

JVM manages heap memory through automatic memory management and garbage collection.

**Q8. Can two reference variables point to the same object?**

Yes.

```java
Employee emp1 = new Employee();

Employee emp2 = emp1;
```

Both references point to the same Employee object.

**Q9. What happens when we assign null to a reference?**

The reference no longer points to its previous object. If no other reachable reference points to that object, it becomes eligible for garbage collection.

**Q10. Is String stored in Stack or Heap?**

String objects are stored in heap memory. String literals can be stored in the String Pool, which is part of heap memory in modern Java.

## 11. Quick Revision

| Concept | Explanation |
|---|---|
| JVM | Executes Java bytecode and manages runtime memory. |
| Stack | Stores method execution frames. |
| Heap | Stores objects and arrays. |
| Stack Frame | Memory area for a method invocation. |
| Reference Variable | Holds a reference to an object. |
| Garbage Collection | Reclaims memory occupied by eligible objects. |
| StackOverflowError | Stack cannot accommodate more frames. |
| OutOfMemoryError | JVM cannot allocate required memory. |
| String Pool | Special area in heap for interned strings. |

**Remember:**

- Stack = Method calls + Local variables + References.
- Heap = Objects + Arrays.
- Each thread has its own stack.
- Heap is shared among threads.
- Garbage Collector manages reclaiming eligible heap objects.