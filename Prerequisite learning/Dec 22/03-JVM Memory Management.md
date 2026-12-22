https://lex.infosysapps.com/web/en/app/toc/lex_auth_0131430523546746883992/overview

# JVM Memory Management – Java

## 1. What is JVM Memory Management?

JVM Memory Management is the process of allocating, using, and releasing memory while executing Java applications.

JVM automatically manages memory using Garbage Collection (GC).

The main responsibilities are:

1. Allocating memory for objects.
2. Managing heap and stack memory.
3. Identifying unused objects.
4. Reclaiming memory occupied by eligible objects.
5. Managing String Pool memory.
6. Detecting and handling memory-related issues.

### JVM Runtime Memory Areas

```text
                  JVM MEMORY
                      |
       +--------------+--------------+
       |                             |
   Shared Areas                 Per-Thread Areas
       |                             |
   +---+--------+                 +--+----------+
   |            |                 |             |
  Heap       Method Area       Java Stack    PC Register
   |            |                 |
 Objects     Class Metadata   Stack Frames
 Arrays      Runtime Constants Local Variables
             Method Metadata   References

       Native Method Stack (per thread)
```

**Important:**
- Heap and Method Area are shared among threads.
- Each thread has its own Java Stack, PC Register and Native Method Stack.


If needed deep use this 

# JVM Memory Areas – Single Java Program

```java
class Employee {

    // METHOD AREA (class metadata and method information)
    // Static field: class-level variable
    static String company = "Infosys";

    // HEAP MEMORY (instance variables belong to the heap object)
    int id = 101;
    String name = "Robin";

    // METHOD AREA: Method information
    public void display(int age) {

        // JAVA STACK: Local variables and method parameters
        int salary = 50000;

        System.out.println("Company: " + company);
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
    }

    // NATIVE METHOD STACK: Native method declaration
    public native void nativeMethod();
}

public class Main {

    public static void main(String[] args) {

        // JAVA STACK: Local variable
        int number = 10;

        // HEAP: Creates Employee object
        // JAVA STACK: emp stores the object reference
        Employee emp = new Employee();

        // JAVA STACK: Method invocation creates a new stack frame
        emp.display(25);

        // PC REGISTER: Tracks the current bytecode instruction
        // (Managed internally by JVM for this thread)

        System.out.println("Number: " + number);
    }
}
```
There are two different things happening:
- `Method definition`: The information about display() is part of the class metadata, stored in the JVM Method Area.
- `Method execution`: When display() is called, JVM creates a stack frame in the current thread's Java Stack.

**Important notes:**

1. Each thread has its own Java Stack and PC Register.
2. Heap and Method Area are shared among threads.
3. The PC Register is maintained internally; developers do not declare it.
4. Native methods are declared using the `native` keyword and require a native implementation.
5. Method Area is a JVM specification concept; HotSpot uses Metaspace for class metadata.

## 2. Garbage Collector (GC)

Garbage Collection is the process of automatically identifying and reclaiming heap memory occupied by objects that are no longer reachable.

Java provides automatic memory management, so developers generally do not manually free objects.

### Why do we need Garbage Collection?

Consider:

```java
public class Main {

    public static void main(String[] args) {

        Employee emp = new Employee();

        emp = null;
    }
}

class Employee {
    int id = 101;
}
```

Initially:

```text
STACK MEMORY             HEAP MEMORY

emp -------------------> Employee Object
                          id = 101
```

After executing:

```java
emp = null;
```

Memory becomes:

```text
STACK MEMORY             HEAP MEMORY

emp = null                Employee Object
                          id = 101
                          (Unreachable)
```

The Employee object becomes eligible for Garbage Collection because no reachable reference points to it.

**Note:** Eligible for GC does not mean it will be collected immediately.

### How does Garbage Collection work?

Garbage Collectors generally perform these activities:

1. Identify objects that are reachable from GC roots.
2. Identify objects that are no longer reachable.
3. Reclaim memory occupied by unreachable objects.
4. Depending on the collector, compact memory to reduce fragmentation.

### What are GC Roots?

GC Roots are starting points used by the Garbage Collector to determine whether objects are reachable.

Examples include:

- References in active thread stacks.
- References from static fields.
- References from JNI handles.
- Certain JVM internal references.

If an object can be reached from a GC Root, it is considered reachable.

### Types of Garbage Collectors

Common garbage collectors available in HotSpot JVM include:

| Garbage Collector | Description |
|---|---|
| Serial GC | Uses a single thread for garbage collection. |
| Parallel GC | Uses multiple threads for garbage collection. |
| G1 GC | Divides the heap into regions and performs garbage collection with a pause-time goal. |
| ZGC | Designed for very low pause times, including large heaps. |
| Shenandoah GC | Designed for low-pause garbage collection. |

**Important:** Different garbage collectors have different performance characteristics. The appropriate collector depends on application requirements.

### How to request Garbage Collection?

```java
System.gc();
```

Or:

```java
Runtime.getRuntime().gc();
```

These methods only request garbage collection. JVM does not guarantee that GC will run immediately.

### finalize() Method

Historically, Java provided the `finalize()` method to perform cleanup before an object was reclaimed.

```java
@Override
protected void finalize() throws Throwable {
    System.out.println("Object is being finalized");
}
```

**Important:**
- `finalize()` is deprecated and should not be used.
- Its execution is not guaranteed.
- Prefer try-with-resources and explicit resource cleanup.

## 3. JVM Heap Memory Management

Heap memory is where Java objects and arrays are generally allocated.

It is shared among all threads in the JVM.

Traditionally, the heap is described using generations:

```text
                  HEAP MEMORY
                       |
          +------------+------------+
          |                         |
       Young Generation         Old Generation
          |
    +-----+------+
    |            |
  Eden       Survivor Spaces
             S0 and S1
```

### Young Generation

New objects are generally allocated in the Young Generation in generational garbage collectors.

It contains:

1. Eden Space
2. Survivor Space S0
3. Survivor Space S1

**Eden Space:**
- Where many new objects are initially allocated.
- Objects that survive collection may be moved to Survivor spaces.

**Survivor Spaces:**
- Hold objects that survive young-generation collections.
- Objects may move between Survivor spaces as they survive collections.

### Old Generation

- Holds objects that survive multiple young-generation collections.
- Long-lived objects are generally promoted to the Old Generation.
- Garbage collection of this area is commonly associated with old or mixed collections, depending on the collector.

**Important:** This generational layout is a conceptual model. Actual heap organization and collection behavior depend on the selected GC implementation.

## 4. String Pool

String Pool is a special area in heap memory used to reuse String objects.

It helps reduce unnecessary duplicate String objects.

### Example 1: String Literal

```java
public class Main {

    public static void main(String[] args) {

        String s1 = "Java";
        String s2 = "Java";

        System.out.println(s1 == s2);
    }
}
```

**Output:**

```text
true
```

**Explanation:**

- JVM checks the String Pool for the literal `"Java"`.
- The first declaration creates or reuses the pooled String.
- The second declaration reuses the same pooled String.
- Both references point to the same object.

### Memory Visualization

```text
STACK MEMORY              STRING POOL (HEAP)

s1 ---------------------> "Java"
                            ^
s2 ------------------------|
```

### Example 2: Using new String()

```java
public class Main {

    public static void main(String[] args) {

        String s1 = "Java";
        String s2 = new String("Java");

        System.out.println(s1 == s2);
        System.out.println(s1.equals(s2));
    }
}
```

**Output:**

```text
false
true
```

**Explanation:**

- `s1` refers to the pooled String.
- `new String("Java")` explicitly creates a separate String object on the heap.
- `==` checks whether both references point to the same object.
- `equals()` checks whether their contents are equal.

### Example 3: intern() Method

The `intern()` method returns the canonical pooled String for the same content.

```java
public class Main {

    public static void main(String[] args) {

        String s1 = new String("Java");

        String s2 = s1.intern();

        String s3 = "Java";

        System.out.println(s2 == s3);
    }
}
```

**Output:**

```text
true
```

**Explanation:**

- `s1` refers to a separately created String object.
- `intern()` returns the pooled reference.
- `s3` refers to the same pooled String.
- Therefore, `s2 == s3` is true.

### String Pool vs Heap

| String Pool | General Heap |
|---|---|
| Special area within heap memory | Stores Java objects and arrays |
| Reuses canonical String instances | Objects are generally allocated separately |
| Helps reduce duplicate String objects | Supports general object allocation |

**Important:** String Pool is part of heap memory, not stack memory.

## 5. What is a Memory Leak?

A memory leak occurs when an application unnecessarily retains references to objects that it no longer needs.

Because these objects are still reachable, Garbage Collector cannot reclaim them.

This can gradually increase memory consumption and eventually cause `OutOfMemoryError`.

### Example of Memory Leak

```java
import java.util.ArrayList;
import java.util.List;

public class Main {

    static List<byte[]> list = new ArrayList<>();

    public static void main(String[] args) {

        while (true) {

            list.add(new byte[1024 * 1024]);

        }
    }
}
```

**Explanation:**

1. A static List is created.
2. The loop continuously creates byte arrays.
3. Every array is added to the List.
4. The List retains references to all these arrays.
5. GC cannot reclaim them while they remain reachable.
6. Heap memory keeps increasing.
7. Eventually, the application may throw OutOfMemoryError.

**Possible error:**

```text
java.lang.OutOfMemoryError: Java heap space
```

### Common Causes of Memory Leaks

1. Static collections retaining unnecessary objects.
2. Unclosed resources such as streams and database connections.
3. Listeners and callbacks that are never removed.
4. Caches without size limits or expiration.
5. Incorrect use of ThreadLocal.
6. Long-lived objects retaining references to unnecessary objects.

### How to Prevent Memory Leaks?

1. Remove unnecessary object references.
2. Avoid unnecessary static collections.
3. Use try-with-resources for resource cleanup.
4. Remove event listeners when no longer required.
5. Use bounded caches with expiration policies.
6. Call `ThreadLocal.remove()` when appropriate.
7. Monitor heap usage regularly.
8. Analyze heap dumps when memory usage grows unexpectedly.

### Example: Proper Resource Management

Instead of:

```java
FileInputStream fis = new FileInputStream("data.txt");

// Read file

fis.close();
```

Prefer:

```java
try (FileInputStream fis = new FileInputStream("data.txt")) {

    // Read file

} catch (Exception e) {
    e.printStackTrace();
}
```

Try-with-resources automatically closes the resource.

**Important:** Memory leaks in Java are usually caused by unnecessarily retained references, not simply by forgetting to call `free()`.

## 6. Memory Analyzer Tool (MAT)

MAT stands for **Eclipse Memory Analyzer Tool**.

It is a tool used to analyze Java heap dumps and investigate memory-related problems.

It helps developers identify:

- Memory leaks.
- Objects consuming large amounts of memory.
- Objects retaining unnecessary references.
- Large collections.
- Memory retention paths.
- Possible causes of OutOfMemoryError.

### Why do we use MAT?

Suppose a Spring Boot application is running.

After some time:

- Memory consumption continuously increases.
- Garbage Collection runs frequently.
- Application becomes slow.
- Eventually, the application throws OutOfMemoryError.

We can capture a heap dump and analyze it using MAT.

### Important Features of MAT

| Feature | Purpose |
|---|---|
| Histogram | Shows object counts and shallow heap usage by class. |
| Dominator Tree | Identifies objects retaining large amounts of memory. |
| Leak Suspects Report | Highlights possible memory leak suspects. |
| Path to GC Roots | Shows why an object is still reachable. |
| Retained Heap | Shows memory that could potentially be reclaimed if an object became unreachable. |
| Shallow Heap | Memory occupied directly by an object. |

### Shallow Heap vs Retained Heap

**Shallow Heap:**

Memory occupied directly by an object itself, excluding objects referenced by it.

**Retained Heap:**

Memory that would become reclaimable if the object and objects exclusively retained through it became unreachable.

Example:

```text
          Employee Object
                |
                |
             Address
                |
                |
             Location
```

If the Employee object is the only object retaining Address and Location, its retained heap includes the memory of all three objects.

## 7. Detecting and Analyzing Memory Leaks

Let's understand the practical process.

### Step 1: Identify High Memory Consumption

Monitor your Java application using:

- JConsole.
- VisualVM.
- Java Mission Control.
- Java Flight Recorder.

Observe:

- Heap memory usage.
- GC activity.
- Object allocation.
- Thread activity.

### Step 2: Capture a Heap Dump

A heap dump is a snapshot of objects present in JVM heap memory at a particular point in time.

You can generate a heap dump using `jcmd`.

First, identify the Java process:

```bash
jcmd -l
```

Example output:

```text
12345 com.example.MyApplication
```

Generate a heap dump:

```bash
jcmd 12345 GC.heap_dump heapdump.hprof
```

Replace `12345` with your application's actual process ID.

Another option is:

```bash
jmap -dump:format=b,file=heapdump.hprof 12345
```

**Note:** Heap dump generation can pause the application and consume additional resources. Plan carefully when doing this in production.

### Step 3: Open Heap Dump in MAT

1. Open Eclipse Memory Analyzer Tool.
2. Select File → Open Heap Dump.
3. Select the `.hprof` file.
4. MAT analyzes the heap dump.
5. Review the available reports.

### Step 4: Analyze Leak Suspects

Open the Leak Suspects Report.

MAT identifies objects that may be responsible for excessive memory retention.

Check:

- Large collections.
- Objects with high retained heap.
- Unexpected object counts.
- Static references.
- Objects retained by application classes.

### Step 5: Analyze Dominator Tree

Dominator Tree helps identify objects retaining large amounts of memory.

Example:

```text
Main
 |
 +--- Static List
       |
       +--- Employee Objects
       |
       +--- Employee Objects
       |
       +--- Employee Objects
```

If a static List retains thousands of unnecessary Employee objects, it may be a memory leak.

### Step 6: Check Path to GC Roots

Select an object and inspect its Path to GC Roots.

This helps determine why the object is still reachable.

Example:

```text
GC Root
   |
   v
Static Variable
   |
   v
ArrayList
   |
   v
Employee Object
```

This indicates that a static variable references the ArrayList, which retains the Employee object.

Investigate whether those references are necessary.

### Step 7: Fix and Verify

After identifying the cause:

1. Fix the unnecessary reference retention.
2. Deploy the corrected application.
3. Monitor heap consumption again.
4. Capture another heap dump if needed.
5. Compare memory behavior before and after the fix.

## 8. Important JVM Memory Monitoring Commands

### 1. Check Java Processes

```bash
jcmd -l
```

Lists Java processes.

### 2. Check JVM Version

```bash
java -version
```

### 3. Check Heap Configuration

```bash
jcmd <PID> GC.heap_info
```

Displays heap information.

### 4. Generate Heap Dump

```bash
jcmd <PID> GC.heap_dump heapdump.hprof
```

Generates a heap dump.

### 5. Enable GC Logging

For modern Java versions:

```bash
java -Xlog:gc* -jar application.jar
```

Enables detailed GC logging.

### 6. Set Maximum Heap Size

```bash
java -Xmx512m -jar application.jar
```

Sets the maximum heap size to 512 MB.

### 7. Set Initial Heap Size

```bash
java -Xms256m -jar application.jar
```

Sets the initial heap size to 256 MB.

### 8. Set Initial and Maximum Heap Size

```bash
java -Xms256m -Xmx512m -jar application.jar
```

- `-Xms`: Initial heap size.
- `-Xmx`: Maximum heap size.

## 9. Important Interview Questions

**Q1. What is Garbage Collection in Java?**

Garbage Collection is the automatic process of identifying and reclaiming heap memory occupied by unreachable objects.

**Q2. Can we force Garbage Collection?**

No. We can request it using `System.gc()`, but JVM does not guarantee immediate execution.

**Q3. What is a GC Root?**

A GC Root is a reference starting point used by the Garbage Collector to determine whether objects are reachable.

**Q4. What is the String Pool?**

String Pool is a special area within heap memory that stores canonical String instances and allows their reuse.

**Q5. What is the difference between `==` and `equals()` for Strings?**

- `==` checks reference identity.
- `equals()` checks String content.

**Q6. What is `intern()`?**

`intern()` returns the canonical pooled String for the same content.

**Q7. What is a memory leak in Java?**

A memory leak occurs when unnecessary objects remain reachable because references to them are retained.

**Q8. Can Garbage Collector collect objects that are not used but still referenced?**

No. If an object remains reachable from a GC Root, GC generally considers it reachable even if the application no longer logically needs it.

**Q9. What is MAT?**

Eclipse Memory Analyzer Tool is used to inspect heap dumps, identify memory retention, and investigate possible memory leaks.

**Q10. What is a heap dump?**

A heap dump is a snapshot of objects and their references in the JVM heap at a particular time.

**Q11. What is the difference between shallow heap and retained heap?**

- Shallow heap: Memory directly occupied by an object.
- Retained heap: Memory that would become reclaimable if that object became unreachable.

**Q12. What is the difference between StackOverflowError and OutOfMemoryError?**

- StackOverflowError: Thread stack cannot accommodate additional frames.
- OutOfMemoryError: JVM cannot allocate required memory.

**Q13. What is the purpose of `-Xms` and `-Xmx`?**

- `-Xms`: Sets initial heap size.
- `-Xmx`: Sets maximum heap size.

**Q14. Is String Pool part of Stack or Heap?**

String Pool is part of heap memory.

**Q15. What is a memory leak suspect report in MAT?**

It is a report that highlights objects and reference chains that may be responsible for excessive memory retention.

## 10. Quick Revision

| Concept | Meaning |
|---|---|
| Garbage Collection | Reclaims memory occupied by unreachable objects. |
| GC Roots | Starting points for reachability analysis. |
| Young Generation | Area for relatively new objects in generational collectors. |
| Old Generation | Area for long-lived objects in generational collectors. |
| Eden Space | Common initial allocation area in generational collectors. |
| Survivor Space | Holds objects surviving young collections. |
| String Pool | Reuses canonical String objects. |
| intern() | Returns the canonical pooled String. |
| Memory Leak | Unnecessary objects remain reachable. |
| Heap Dump | Snapshot of heap objects and references. |
| MAT | Tool for analyzing heap dumps. |
| Histogram | Displays object counts and shallow heap usage by class. |
| Dominator Tree | Identifies objects retaining large amounts of memory. |
| Path to GC Roots | Shows why an object remains reachable. |
| `-Xms` | Initial heap size. |
| `-Xmx` | Maximum heap size. |
| `jcmd` | JVM diagnostic command-line tool. |

## 11. Recommended Learning Order

1. JVM Memory Structure.
2. Stack and Heap.
3. Garbage Collection fundamentals.
4. Young and Old Generation.
5. String Pool and `intern()`.
6. Memory Leak concepts.
7. Heap Dump generation.
8. Eclipse MAT – Histogram and Dominator Tree.
9. Path to GC Roots.
10. GC Logging and JVM monitoring.

**Key takeaway:** Garbage Collection handles unreachable objects automatically, but it cannot fix memory leaks caused by unnecessary references that are still reachable.



# Java Garbage Collectors

Java provides different Garbage Collectors (GC) to automatically reclaim memory occupied by unreachable objects.

The three collectors covered here are:

1. Serial Garbage Collector
2. Parallel Garbage Collector
3. CMS (Concurrent Mark Sweep) Garbage Collector

---

## 1. Serial Garbage Collector

The Serial Garbage Collector uses a **single thread** to perform garbage collection.

- Only one GC thread performs collection.
- Application threads are paused during garbage collection.
- It is suitable for small applications with limited heap memory.
- It has relatively low GC overhead.

### How it works

```text
Application Threads
        |
        | Stop
        v
Garbage Collection
    (Single Thread)
        |
        | Complete
        v
Application Threads Resume
```

### Enable Serial GC

```bash
java -XX:+UseSerialGC Main
```

### Advantages

- Simple and lightweight.
- Low memory overhead.
- Suitable for small applications.

### Disadvantages

- Stop-the-world pauses.
- Not suitable for applications requiring high throughput or low latency.

### Example use cases

- Small Java applications.
- Command-line tools.
- Applications with limited memory.

---

## 2. Parallel Garbage Collector

The Parallel Garbage Collector uses **multiple threads** to perform garbage collection.

It is also known as the Throughput Collector.

- Multiple GC threads work simultaneously.
- Application threads are paused during the collection phases.
- It aims to maximize application throughput.
- Suitable for applications with multiple CPU cores.

### How it works

```text
Application Threads
        |
        | Stop
        v
Garbage Collection
        |
   +----+----+----+
   |    |    |    |
  GC1  GC2  GC3  GC4
   |    |    |    |
   +----+----+----+
        |
        | Complete
        v
Application Threads Resume
```

### Enable Parallel GC

```bash
java -XX:+UseParallelGC Main
```

### Advantages

- Faster garbage collection using multiple threads.
- Good application throughput.
- Uses multiple CPU cores.

### Disadvantages

- Stop-the-world pauses still occur.
- Pause duration can be significant with large heaps.
- Uses more CPU resources during collection.

### Example use cases

- Batch processing applications.
- Backend applications focused on throughput.
- Applications that can tolerate occasional GC pauses.

---

## 3. CMS (Concurrent Mark Sweep) Garbage Collector

CMS stands for **Concurrent Mark Sweep**.

It was designed to reduce garbage collection pause times by performing most of its work concurrently with application threads.

Unlike Serial and Parallel GC, CMS performs several GC phases while application threads continue running.

### How it works

CMS mainly works with the Old Generation.

Its major phases are:

1. Initial Mark
2. Concurrent Mark
3. Concurrent Preclean
4. Remark
5. Concurrent Sweep
6. Concurrent Reset

### CMS workflow

```text
Application Threads Running
          |
          v
Initial Mark
(Stop the World)
          |
          v
Concurrent Mark
(Application continues)
          |
          v
Concurrent Preclean
(Application continues)
          |
          v
Remark
(Stop the World)
          |
          v
Concurrent Sweep
(Application continues)
          |
          v
Concurrent Reset
(Application continues)
```

### Important points

- Initial Mark and Remark involve stop-the-world pauses.
- Most marking and sweeping work happens concurrently.
- It was designed for applications requiring shorter GC pauses.
- CMS does not compact the Old Generation by default.
- It can suffer from memory fragmentation.

### Enable CMS GC

CMS was deprecated in Java 9 and removed in Java 14.

For older Java versions where CMS is available:

```bash
java -XX:+UseConcMarkSweepGC Main
```

**Important:** Do not use CMS for modern Java applications running on Java 14 or later. Consider G1 GC or ZGC instead.

### Advantages

- Most GC work happens concurrently with application execution.
- Designed to reduce pause times.
- Useful for latency-sensitive applications.

### Disadvantages

- Can cause memory fragmentation.
- Uses CPU resources concurrently with the application.
- May require additional heap space.
- Can experience concurrent mode failures if it cannot reclaim memory quickly enough.

---

## 4. Comparison: Serial vs Parallel vs CMS

| Feature | Serial GC | Parallel GC | CMS GC |
|---|---|---|---|
| GC threads | Single | Multiple | Multiple |
| Application pauses | Yes | Yes | Some phases |
| Main focus | Simplicity | Throughput | Low pause times |
| Concurrent collection | No | No | Yes |
| Compaction | Yes | Yes | Not by default |
| Suitable for | Small applications | High throughput | Low-latency applications |
| Current status | Available | Available | Removed in Java 14 |

---

## 5. Important Interview Questions

**Q1. What is Serial GC?**

Serial GC uses a single thread to perform garbage collection. Application threads are paused during collection.

**Q2. What is Parallel GC?**

Parallel GC uses multiple threads to perform garbage collection simultaneously to improve throughput.

**Q3. What is CMS GC?**

CMS is a concurrent garbage collector designed to reduce application pause times by performing most of its marking and sweeping work concurrently.

**Q4. What is the difference between Serial and Parallel GC?**

Serial GC uses one GC thread, whereas Parallel GC uses multiple GC threads.

**Q5. What is the difference between Parallel GC and CMS?**

Parallel GC focuses on throughput and pauses application threads during collection. CMS performs most of its collection work concurrently with application threads to reduce pause times.

**Q6. Why was CMS removed?**

CMS had drawbacks such as memory fragmentation, additional CPU overhead and concurrent mode failures. G1 became the default collector in Java 9, and CMS was removed in Java 14.

---

## 6. Quick Revision

| Collector | Remember this |
|---|---|
| Serial GC | Single-threaded GC |
| Parallel GC | Multi-threaded GC, focuses on throughput |
| CMS GC | Concurrent marking and sweeping, focuses on reducing pauses |

**Remember:** Garbage Collectors differ mainly in how they balance application throughput, pause time, CPU usage and memory overhead.