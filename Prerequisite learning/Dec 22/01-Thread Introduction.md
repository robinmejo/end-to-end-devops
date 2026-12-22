https://lex.infosysapps.com/web/en/app/toc/lex_auth_013343593723183104574/overview

# Java Multithreading – Thread Introduction

## 1. What is a Thread?

A **thread** is a lightweight unit of execution within a process.

A process can contain multiple threads, and each thread can execute a different task independently.

**Example:**

Consider a music application:

- Thread 1: Plays music.
- Thread 2: Downloads songs.
- Thread 3: Updates the user interface.

All these tasks can execute concurrently.

## 2. What is Multithreading?

Multithreading is the process of executing multiple threads concurrently within a single process.

### Advantages of Multithreading

1. Better CPU utilization.
2. Improves application responsiveness.
3. Allows multiple tasks to execute concurrently.
4. Reduces idle time.
5. Useful for background operations.

### Process vs Thread

| Process | Thread |
|---|---|
| Independent program in execution | Unit of execution inside a process |
| Has its own memory space | Shares process memory with other threads |
| More resource-intensive | Lightweight |
| Communication is comparatively expensive | Communication is comparatively easier |

## 3. How to Create a Thread in Java?

Java provides two common ways to create and execute a thread:

1. Extending the `Thread` class.
2. Implementing the `Runnable` interface.

### Method 1: Extending Thread Class

We can create a thread by extending the predefined `Thread` class and overriding its `run()` method.

**Example:**

```java
class MyThread extends Thread {

    @Override
    public void run() {
        System.out.println("Thread is running");
    }
}

public class Main {
    public static void main(String[] args) {

        MyThread t1 = new MyThread();

        t1.start();
    }
}
```

**Output:**

```text
Thread is running
```

**Explanation:**

- `MyThread extends Thread`: Inherits the Thread class.
- `run()`: Contains the task that the thread should execute.
- `new MyThread()`: Creates a thread object.
- `start()`: Starts a new thread and internally invokes its `run()` method.

**Important:** Calling `start()` creates a new execution thread. Calling `run()` directly is just a normal method call and does not start a new thread.

### Method 2: Implementing Runnable Interface

We can create a thread by implementing the `Runnable` interface.

**Example:**

```java
class MyTask implements Runnable {

    @Override
    public void run() {
        System.out.println("Runnable thread is running");
    }
}

public class Main {
    public static void main(String[] args) {

        MyTask task = new MyTask();

        Thread t1 = new Thread(task);

        t1.start();
    }
}
```

**Output:**

```text
Runnable thread is running
```

**Explanation:**

- `Runnable` is an interface.
- It contains the `run()` method.
- `MyTask` implements Runnable and provides the implementation.
- `Thread` accepts the Runnable object.
- `start()` starts a new thread.

### Thread vs Runnable

| Thread | Runnable |
|---|---|
| Class | Interface |
| Extend Thread | Implement Runnable |
| Cannot extend another class simultaneously | Can extend another class |
| Task and thread are coupled | Task and thread are separated |
| Less flexible | More flexible |

**Recommendation:** Implementing `Runnable` is generally preferred because Java supports single class inheritance, and it separates the task from the thread executing it.

## 4. Important Methods of Thread Class

### 1. start()

Starts a new thread and internally invokes the `run()` method.

```java
Thread t1 = new Thread(() -> {
    System.out.println("Thread started");
});

t1.start();
```

### 2. run()

Contains the code executed by the thread.

```java
public void run() {
    System.out.println("Thread is executing");
}
```

Calling `run()` directly does not create a new thread.

### 3. sleep()

Pauses the currently executing thread for a specified duration.

```java
try {
    Thread.sleep(1000);
} catch (InterruptedException e) {
    Thread.currentThread().interrupt();
}
```

1000 milliseconds = 1 second.

### 4. join()

Makes the current thread wait until the specified thread finishes execution.

```java
class MyTask extends Thread {

    public void run() {
        System.out.println("Child thread running");
    }
}

public class Main {

    public static void main(String[] args) throws InterruptedException {

        MyTask t1 = new MyTask();

        t1.start();

        t1.join();

        System.out.println("Main thread running");
    }
}
```

**Output:**

```text
Child thread running
Main thread running
```

Here, the main thread waits for the child thread to complete.

### 5. getName()

Returns the name of the thread.

```java
Thread t1 = new Thread();

System.out.println(t1.getName());
```

Default output:

```text
Thread-0
```

### 6. setName()

Sets the name of a thread.

```java
Thread t1 = new Thread();

t1.setName("MyWorker");

System.out.println(t1.getName());
```

**Output:**

```text
MyWorker
```

### 7. currentThread()

Returns the currently executing thread.

```java
System.out.println(Thread.currentThread().getName());
```

**Output (when called from main):**

```text
main
```

### 8. getPriority()

Returns the priority of a thread.

```java
Thread t1 = new Thread();

System.out.println(t1.getPriority());
```

Default priority:

```text
5
```

### 9. setPriority()

Sets the priority of a thread.

```java
Thread t1 = new Thread();

t1.setPriority(Thread.MAX_PRIORITY);
```

Thread priority values:

| Constant | Value |
|---|---:|
| MIN_PRIORITY | 1 |
| NORM_PRIORITY | 5 |
| MAX_PRIORITY | 10 |

**Note:** Thread priority does not guarantee execution order. Scheduling depends on the JVM and operating system.

### 10. isAlive()

Checks whether a thread has been started and has not yet terminated.

```java
Thread t1 = new Thread(() -> {
    System.out.println("Running");
});

System.out.println(t1.isAlive());

t1.start();

System.out.println(t1.isAlive());
```

The second output is not guaranteed to be `true`, because the thread may finish before the check.

|Part|	Meaning|
|---|---|
|`()`|	No parameters because run() takes no arguments|
|`->`|	Lambda operator|
|`{ }`|	Method implementation|
|`System.out.println()`|	Task to execute|

# Java Thread – Three Ways to Create a Thread

## 1. Lambda Expression

```java
Thread t1 = new Thread(() -> {
    System.out.println("Running");
});

t1.start();
```

## 2. Anonymous Class (Without Lambda)

```java
Thread t1 = new Thread(new Runnable() {

    @Override
    public void run() {
        System.out.println("Running");
    }
});

t1.start();
```

## 3. Separate Class (Implementing Runnable)

```java
class MyTask implements Runnable {

    @Override
    public void run() {
        System.out.println("Running");
    }
}

public class Main {
    public static void main(String[] args) {

        MyTask task = new MyTask();

        Thread t1 = new Thread(task);

        t1.start();
    }
}
```

## Remember the Conversion

```text
Lambda Expression
       ↓
Anonymous Class
       ↓
Separate Runnable Class
```

All three approaches provide an implementation of the `Runnable` interface's `run()` method.

### 11. interrupt()

Interrupts a thread, usually to request that it stop waiting or sleeping and respond to cancellation.

```java
Thread t1 = new Thread(() -> {
    try {
        Thread.sleep(5000);
    } catch (InterruptedException e) {
        System.out.println("Thread interrupted");
        Thread.currentThread().interrupt();
    }
});

t1.start();
t1.interrupt();
```

**Possible output:**

```text
Thread interrupted
```

### 12. yield()

Suggests to the thread scheduler that the current thread is willing to yield its current use of the CPU.

```java
Thread.yield();
```

It is only a hint; the scheduler may ignore it.

## 5. Thread Life Cycle

A Java thread has six official states, defined in the `Thread.State` enum.

### Thread Life Cycle Diagram

```text
          NEW
           |
         start()
           |
           v
        RUNNABLE
           |
           | CPU scheduling
           v
        RUNNING
           |
           | sleep() / wait() / join()
           v
   TIMED_WAITING / WAITING
           |
           | Time expires / notify() / completion
           v
        RUNNABLE
           |
           | Execution completed
           v
      TERMINATED
```

**Important:** `RUNNING` is not a separate state in Java's official `Thread.State` enum. Running and ready-to-run threads are both represented by `RUNNABLE`.

### 1. NEW

A thread object is created, but `start()` has not been called.

```java
Thread t1 = new Thread();

System.out.println(t1.getState());
```

Output:

```text
NEW
```

### 2. RUNNABLE

After calling `start()`, the thread enters the RUNNABLE state.

It may be waiting for CPU time or actively executing.

```java
Thread t1 = new Thread();

t1.start();
```

### 3. BLOCKED

A thread enters the BLOCKED state when it is waiting to acquire a monitor lock to enter a synchronized block or method.

```java
synchronized (lock) {
    // Only one thread can hold this lock at a time.
}
```

### 4. WAITING

A thread enters the WAITING state when it waits indefinitely for another thread to perform a particular action.

Examples:

- `wait()`
- `join()` without a timeout

```java
synchronized (lock) {
    lock.wait();
}
```

### 5. TIMED_WAITING

A thread enters the TIMED_WAITING state when it waits for a specified amount of time.

Examples:

- `Thread.sleep(1000)`
- `wait(1000)`
- `join(1000)`

```java
Thread.sleep(1000);
```

### 6. TERMINATED

A thread enters the TERMINATED state when its `run()` method finishes or exits due to an uncaught exception.

```java
Thread t1 = new Thread(() -> {
    System.out.println("Task completed");
});

t1.start();
```

Once terminated, a thread cannot be restarted.

Calling `start()` again on the same thread object throws `IllegalThreadStateException`.

## 6. Complete Thread Life Cycle Example

```java
public class Main {

    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(() -> {

            System.out.println("Child thread is running");

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            System.out.println("Child thread completed");
        });

        System.out.println("Before start: " + t1.getState());

        t1.start();

        System.out.println("After start: " + t1.getState());

        t1.join();

        System.out.println("After completion: " + t1.getState());
    }
}
```

**Possible output:**

```text
Before start: NEW
After start: RUNNABLE
Child thread is running
Child thread completed
After completion: TERMINATED
```

Note: The exact state observed immediately after `start()` is timing-dependent.

## 7. Important Interview Questions

**Q1. What is the difference between start() and run()?**

- `start()` creates a new execution thread and invokes `run()` on it.
- `run()` called directly executes like a normal method on the calling thread.

**Q2. Can we call start() twice on the same thread?**

No. It throws `IllegalThreadStateException`.

**Q3. Can we extend Thread and implement Runnable together?**

Yes. A class can extend Thread and implement Runnable, but usually there is no need to do both.

**Q4. What is the difference between sleep() and wait()?**

| sleep() | wait() |
|---|---|
| Method of Thread class | Method of Object class |
| Pauses the current thread | Makes the thread wait for notification or timeout |
| Does not release held monitor locks | Releases the monitor lock of the object on which it is called |
| Can be called without synchronized | Must be called while owning that object's monitor |

**Q5. What is the difference between join() and sleep()?**

- `sleep()` pauses the current thread for a specified time.
- `join()` makes the current thread wait for another thread to finish.

**Q6. What is a daemon thread?**

A daemon thread is a background service thread that does not prevent the JVM from exiting when all non-daemon threads have finished.

Example:

```java
Thread t1 = new Thread(() -> {
    while (true) {
        System.out.println("Background task");
    }
});

t1.setDaemon(true);
t1.start();
```

`setDaemon(true)` must be called before `start()`.

**Q7. Can a terminated thread be restarted?**

No. Create a new Thread object to execute the task again.

## 8. Quick Revision

| Concept | Meaning |
|---|---|
| Thread | Lightweight unit of execution |
| Multithreading | Concurrent execution of multiple threads |
| start() | Starts a new thread |
| run() | Contains the task |
| sleep() | Pauses current thread |
| join() | Waits for another thread to finish |
| interrupt() | Requests interruption |
| currentThread() | Returns current thread |
| isAlive() | Checks whether thread is alive |
| Runnable | Interface for defining a task |
| BLOCKED | Waiting to acquire a monitor lock |
| WAITING | Waiting indefinitely |
| TIMED_WAITING | Waiting for a specified duration |
| TERMINATED | Thread execution has finished |

---

## 9. Practice Questions

1. What happens if we call `run()` instead of `start()`?
2. Can we create a thread without extending the Thread class?
3. What is the difference between `Thread` and `Runnable`?
4. Why is `sleep()` static?
5. Why does `wait()` release the lock but `sleep()` does not?
6. Can we restart a terminated thread?
7. What are the six official Java thread states?
8. What happens when a thread is interrupted during sleep?
9. What is the difference between BLOCKED and WAITING?
10. What is the purpose of `join()`?

**Recommended next topic:** Thread Synchronization, Race Conditions, and Deadlocks.

# Java Multithreading – Practice Questions and Answers

## 1. What happens if we call `run()` instead of `start()`?

- `start()` creates a new thread and internally invokes `run()`.
- `run()` called directly behaves like a normal method.
- No new thread is created when we call `run()` directly.

**Example:**

```java
Thread t1 = new Thread(() -> {
    System.out.println(Thread.currentThread().getName());
});

t1.run();   // Executes on main thread
t1.start(); // Executes on a new thread
```

## 2. Can we create a thread without extending the Thread class?

**Yes.** We can implement the `Runnable` interface.

```java
class MyTask implements Runnable {

    @Override
    public void run() {
        System.out.println("Thread is running");
    }
}

public class Main {
    public static void main(String[] args) {

        MyTask task = new MyTask();

        Thread t1 = new Thread(task);

        t1.start();
    }
}
```

We can also use lambda expressions because `Runnable` is a functional interface.

```java
Thread t1 = new Thread(() -> {
    System.out.println("Thread is running");
});

t1.start();
```

## 3. What is the difference between Thread and Runnable?

| Thread | Runnable |
|---|---|
| Thread is a class. | Runnable is an interface. |
| We extend Thread. | We implement Runnable. |
| Task and thread are coupled. | Task and thread are separated. |
| Cannot extend another class simultaneously. | Can extend another class while implementing Runnable. |
| Less flexible. | More flexible. |

**Recommendation:** Implementing Runnable is generally preferred because it separates the task from the thread executing it.

## 4. Why is sleep() static?

`Thread.sleep()` is static because it pauses the currently executing thread, not the thread object on which the method is called.

**Example:**

```java
Thread.sleep(2000);
```

This pauses the current thread for 2 seconds.

**Important:** Even if we call `t1.sleep(2000)`, it pauses the current executing thread, not necessarily `t1`.

## 5. Why does wait() release the lock but sleep() does not?

### wait()

- `wait()` is a method of the Object class.
- It must be called while holding that object's monitor lock.
- It releases that object's monitor lock while waiting.
- It can resume after notification, interruption, or timeout (if a timeout is specified).

### sleep()

- `sleep()` is a static method of the Thread class.
- It pauses the currently executing thread.
- It does not release any monitor locks held by that thread.

**Example:**

```java
synchronized (lock) {

    lock.wait();  // Releases lock's monitor

    Thread.sleep(2000); // Does not release monitor
}
```

## 6. Can we restart a terminated thread?

**No.** A terminated thread cannot be restarted.

Calling `start()` again on the same Thread object throws `IllegalThreadStateException`.

**Example:**

```java
Thread t1 = new Thread(() -> {
    System.out.println("Running");
});

t1.start();

t1.join();

t1.start(); // IllegalThreadStateException
```

To execute the task again, create a new Thread object.

## 7. What are the six official Java thread states?

Java provides six thread states through the `Thread.State` enum.

| State | Meaning |
|---|---|
| NEW | Thread object created, but start() not called. |
| RUNNABLE | Thread is ready to run or currently executing. |
| BLOCKED | Waiting to acquire a monitor lock. |
| WAITING | Waiting indefinitely for another thread's action. |
| TIMED_WAITING | Waiting for a specified amount of time. |
| TERMINATED | Thread execution has completed. |

**Important:** RUNNING is not a separate official Java thread state. A running thread is represented by RUNNABLE.

## 8. What happens when a thread is interrupted during sleep?

When a sleeping thread is interrupted:

1. The thread's sleep is terminated early.
2. An `InterruptedException` is thrown.
3. The thread can handle the exception.
4. The interrupted status is cleared when `InterruptedException` is thrown.

**Example:**

```java
Thread t1 = new Thread(() -> {

    try {
        Thread.sleep(5000);
    } catch (InterruptedException e) {
        System.out.println("Thread interrupted");
        Thread.currentThread().interrupt();
    }
});

t1.start();

t1.interrupt();
```

**Possible output:**

```text
Thread interrupted
```

## 9. What is the difference between BLOCKED and WAITING?

| BLOCKED | WAITING |
|---|---|
| Waiting to acquire a monitor lock. | Waiting for another thread's action. |
| Happens when another thread owns the required lock. | Happens through methods such as wait() or join(). |
| Automatically becomes eligible to acquire the lock when available. | Resumes after notification or the awaited thread completes, depending on the operation. |
| Does not execute until it acquires the lock. | Does not execute until its waiting condition is satisfied. |

**Example of BLOCKED:**

```java
synchronized (lock) {
    // Another thread is holding this lock.
    // A second thread trying to enter is BLOCKED.
}
```

**Example of WAITING:**

```java
synchronized (lock) {
    lock.wait();
}
```

## 10. What is the purpose of join()?

`join()` makes the currently executing thread wait until another specified thread completes execution.

**Example:**

```java
public class Main {

    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(() -> {
            System.out.println("Child thread running");
        });

        t1.start();

        t1.join();

        System.out.println("Main thread running");
    }
}
```

**Output:**

```text
Child thread running
Main thread running
```

**Explanation:**

1. Main thread creates and starts the child thread.
2. `t1.join()` makes the main thread wait.
3. Child thread completes execution.
4. Main thread resumes execution.

### Quick Revision

| Method | Purpose |
|---|---|
| start() | Starts a new thread. |
| run() | Contains the thread's task. |
| sleep() | Pauses the current thread. |
| wait() | Makes a thread wait and releases the object's monitor. |
| notify() | Wakes one thread waiting on the object's monitor. |
| notifyAll() | Wakes all threads waiting on the object's monitor. |
| join() | Waits for another thread to finish. |
| interrupt() | Requests interruption of a thread. |
| yield() | Hints that the current thread is willing to yield CPU time. |
| isAlive() | Checks whether a thread has started and not yet terminated. |