https://lex.infosysapps.com/web/en/app/toc/lex_auth_013553793365712896875/overview


# OOPS – Object-Oriented Programming in Java

## 1. What is OOPS?

OOPS stands for **Object-Oriented Programming System**. It is a programming paradigm based on objects and classes.

It helps us develop applications using reusable, modular, maintainable and scalable code.

### Four Pillars of OOPS

1. **Abstraction** – Hiding implementation details and exposing only essential functionality.
2. **Encapsulation** – Binding data and methods together and restricting direct access to data.
3. **Inheritance** – Acquiring properties and behaviours from a parent class.
4. **Polymorphism** – One interface or method name having multiple implementations.

---

# 2. Class and Object

## Class

A class is a blueprint or template used to create objects.

It defines:
- Fields / Variables (State)
- Methods (Behaviour)
- Constructors (Object initialization)
- Blocks and nested classes

### Syntax

```java
class Car {

    // Instance variables
    String brand;
    String color;

    // Method
    void start() {
        System.out.println("Car is starting");
    }
}
```

## Object

An object is an instance of a class.

An object has:
- **State:** Data or properties of an object.
- **Behaviour:** Actions performed by an object.
- **Identity:** Unique identity of an object.

### Creating an Object

```java
public class Main {

    public static void main(String[] args) {

        // Object creation
        Car car = new Car();

        // Assigning values
        car.brand = "BMW";
        car.color = "Black";

        // Accessing methods
        car.start();

        System.out.println(car.brand);
        System.out.println(car.color);
    }
}
```

### What happens internally?

```java
Car car = new Car();
```

- `Car` – Class name / reference type.
- `car` – Reference variable.
- `new` – Allocates memory for an object.
- `Car()` – Constructor invocation.
- The reference variable refers to the newly created object.

Objects are generally allocated on the heap, while local reference variables are typically stored in the stack frame.

### Constructor

A constructor initializes an object when it is created.

```java
class Student {

    String name;
    int age;

    // Parameterized constructor
    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println(name + " " + age);
    }
}
```

```java
public class Main {
    public static void main(String[] args) {

        Student student = new Student("Robin", 25);
        student.display();
    }
}
```

**Important points:**
- Constructor name must be the same as the class name.
- Constructor does not have a return type.
- Constructors can be overloaded.
- Constructors are not inherited.
- If no constructor is explicitly declared, Java provides a default no-argument constructor.
- `this` refers to the current object.

---

# 3. Abstraction

## Definition

Abstraction is the process of hiding internal implementation details and exposing only the essential functionality to the user.

It focuses on **WHAT an object does rather than HOW it does it.**

### Real-world example

When we use an ATM:
- We insert a card.
- Enter the PIN.
- Select the withdrawal option.
- Receive money.

We don't need to know the internal banking transaction implementation.

### Abstraction in Java

Abstraction can be achieved using:

1. Abstract classes
2. Interfaces

## A. Abstract Class

An abstract class is declared using the `abstract` keyword.

It can contain:
- Abstract methods (without implementation).
- Concrete methods (with implementation).
- Constructors.
- Instance variables.
- Static methods.

### Example

```java
abstract class Animal {

    // Abstract method
    abstract void sound();

    // Concrete method
    void eat() {
        System.out.println("Animal is eating");
    }
}
```

```java
class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}
```

```java
public class Main {
    public static void main(String[] args) {

        Animal animal = new Dog();

        animal.sound();
        animal.eat();
    }
}
```

**Output:**

```text
Dog barks
Animal is eating
```

### Important points

- We cannot create an object directly from an abstract class.
- An abstract class can have both abstract and non-abstract methods.
- A child class must implement inherited abstract methods unless it is also abstract.
- Abstract classes support constructors.
- Abstract classes can have instance variables.

## B. Interface

An interface defines a contract that implementing classes agree to follow.

It is declared using the `interface` keyword.

### Example

```java
interface Payment {

    void pay(double amount);
}
```

```java
class UpiPayment implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Paid using UPI: " + amount);
    }
}
```

```java
class CardPayment implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Paid using Card: " + amount);
    }
}
```

```java
public class Main {
    public static void main(String[] args) {

        Payment payment = new UpiPayment();
        payment.pay(1000);

        payment = new CardPayment();
        payment.pay(2000);
    }
}
```

### Abstract Class vs Interface

| Abstract Class | Interface |
|---|---|
| Uses `abstract class` | Uses `interface` |
| Extended using `extends` | Implemented using `implements` |
| Can have instance variables | Fields are implicitly public static final |
| Can have constructors | Cannot have constructors |
| Can have abstract and concrete methods | Can have abstract, default, static and private methods |
| A class can extend only one class | A class can implement multiple interfaces |
| Supports shared state and behaviour | Primarily defines a contract |

**Note:** Modern Java interfaces can contain `default`, `static` and `private` methods.

---

# 4. Encapsulation

## Definition

Encapsulation is the process of wrapping data (variables) and methods into a single unit (class) and restricting direct access to the data.

It is generally achieved using:

- Private variables
- Public getter methods
- Public setter methods
- Access modifiers

### Real-world example

Consider a bank account.

We should not allow anyone to directly modify the account balance.

Instead, we provide controlled operations such as deposit and withdrawal.

### Example

```java
class BankAccount {

    // Private data
    private double balance;

    // Constructor
    BankAccount(double balance) {
        this.balance = balance;
    }

    // Getter
    public double getBalance() {
        return balance;
    }

    // Deposit method
    public void deposit(double amount) {

        if (amount > 0) {
            balance += amount;
        }
    }

    // Withdrawal method
    public void withdraw(double amount) {

        if (amount > 0 && amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Invalid withdrawal");
        }
    }
}
```

```java
public class Main {
    public static void main(String[] args) {

        BankAccount account = new BankAccount(5000);

        account.deposit(2000);
        account.withdraw(1000);

        System.out.println(account.getBalance());
    }
}
```

**Output:**

```text
6000.0
```

### Important points

- Private variables cannot be accessed directly outside their class.
- Getters retrieve values.
- Setters modify values with controlled validation.
- Encapsulation provides data hiding and controlled access.
- It improves maintainability and security of application code.

### Access Modifiers in Java

| Modifier | Same Class | Same Package | Subclass (Different Package) | Other Packages |
|---|---|---|---|---|
| private | Yes | No | No | No |
| default | Yes | Yes | No | No |
| protected | Yes | Yes | Yes* | No |
| public | Yes | Yes | Yes | Yes |

*Protected access in another package is available through inheritance, subject to Java's access rules.*

---

# 5. Inheritance

## Definition

Inheritance is an OOPS concept in which one class acquires the properties and methods of another class.

It promotes code reusability and establishes an IS-A relationship.

### Terminology

- Parent class – Superclass / Base class.
- Child class – Subclass / Derived class.
- `extends` – Keyword used for class inheritance.

### Example

```java
// Parent class
class Animal {

    void eat() {
        System.out.println("Animal is eating");
    }
}

// Child class
class Dog extends Animal {

    void bark() {
        System.out.println("Dog is barking");
    }
}
```

```java
public class Main {
    public static void main(String[] args) {

        Dog dog = new Dog();

        dog.eat();   // Inherited method
        dog.bark();  // Child class method
    }
}
```

### Types of Inheritance

#### 1. Single Inheritance

One child class inherits from one parent class.

```text
Animal
   |
  Dog
```

```java
class Animal {
    void eat() {}
}

class Dog extends Animal {
    void bark() {}
}
```

#### 2. Multilevel Inheritance

A class inherits from a child class, creating multiple levels.

```text
Animal
   |
  Dog
   |
 Puppy
```

```java
class Animal {
    void eat() {}
}

class Dog extends Animal {
    void bark() {}
}

class Puppy extends Dog {
    void weep() {}
}
```

#### 3. Hierarchical Inheritance

Multiple child classes inherit from the same parent class.

```text
       Animal
       /    \
     Dog    Cat
```

```java
class Animal {
    void eat() {}
}

class Dog extends Animal {
    void bark() {}
}

class Cat extends Animal {
    void meow() {}
}
```

#### 4. Multiple Inheritance

One class inheriting from multiple parent classes.

Java does not support multiple inheritance through classes because it can create ambiguity (diamond problem).

However, Java supports multiple inheritance of type through interfaces.

```java
interface Camera {
    void takePhoto();
}

interface MusicPlayer {
    void playMusic();
}

class Smartphone implements Camera, MusicPlayer {

    public void takePhoto() {
        System.out.println("Taking photo");
    }

    public void playMusic() {
        System.out.println("Playing music");
    }
}
```

#### 5. Hybrid Inheritance

Combination of two or more inheritance types.

Java can achieve supported hybrid inheritance structures using interfaces, but not multiple class inheritance.

### Important keywords

| Keyword | Purpose |
|---|---|
| extends | Inherit a class or extend an interface |
| implements | Implement interfaces |
| super | Access parent class constructor, method or field |
| this | Refer to current object |
| final | Prevent class inheritance or method overriding when applied to a class or method |

### Method Overriding

When a child class provides its own implementation of an inherited method, it is called method overriding.

```java
class Animal {

    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}
```

---

# 6. Polymorphism

## Definition

Polymorphism means **one name, many forms**.

It allows the same method name or reference type to exhibit different behaviours depending on the context.

Java supports two major types:

1. Compile-time polymorphism (Method Overloading).
2. Runtime polymorphism (Method Overriding).

## A. Compile-Time Polymorphism (Method Overloading)

When multiple methods have the same name but different parameter lists within a class, it is called method overloading.

The compiler determines which method to invoke based on the arguments.

### Example

```java
class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }
}
```

```java
public class Main {
    public static void main(String[] args) {

        Calculator calculator = new Calculator();

        System.out.println(calculator.add(10, 20));

        System.out.println(calculator.add(10, 20, 30));

        System.out.println(calculator.add(10.5, 20.5));
    }
}
```

**Important points:**

- Method name must be the same.
- Parameters must differ in number, type or order.
- Changing only the return type does not achieve method overloading.
- It is also called static polymorphism.

## B. Runtime Polymorphism (Method Overriding)

When a child class overrides a parent class method, the JVM determines which implementation to execute based on the actual object type.

It is also called dynamic method dispatch.

### Example

```java
class Animal {

    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {

    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}
```

```java
public class Main {
    public static void main(String[] args) {

        Animal animal;

        animal = new Dog();
        animal.sound();

        animal = new Cat();
        animal.sound();
    }
}
```

**Output:**

```text
Dog barks
Cat meows
```

### Important concept: Parent reference and Child object

```java
Animal animal = new Dog();
```

Here:

- `Animal` – Reference type.
- `animal` – Reference variable.
- `Dog` – Actual object type.
- Overridden instance methods are resolved at runtime based on the actual object.

Even though the reference is of type `Animal`, the overridden `Dog` implementation executes.

**Important:** If the method is not overridden in `Dog`, the inherited `Animal` implementation executes.
**Very Important:** Java decides which `static method` to call based on the `reference type`, not the actual object type.

### Method Overloading vs Overriding

| Overloading | Overriding |
|---|---|
| Same class or inherited methods | Parent-child relationship required |
| Same method name | Same method signature (subject to overriding rules) |
| Different parameter lists | Same parameter list |
| Compile-time polymorphism | Runtime polymorphism |
| Return type can differ if parameters differ | Return type must be same or covariant |
| Static methods can be overloaded | Static methods are hidden, not overridden |

---

# 7. Important OOPS Concepts for Interviews

## IS-A Relationship

Represents inheritance.

Example:

```java
class Dog extends Animal {}
```

A Dog IS-A Animal.

## HAS-A Relationship

Represents association between objects, commonly implemented using composition or aggregation.

Example:

```java
class Engine {
    void start() {
        System.out.println("Engine started");
    }
}

class Car {

    Engine engine = new Engine();

    void startCar() {
        engine.start();
    }
}
```
Above is composition why ? 
- 1. Car creates the Engine object using new Engine().
- 2. Car owns and manages the engine reference.

A Car HAS-A Engine.

``` java
class Engine {
    void start() {
        System.out.println("Engine started");
    }
}

class Car {

    Engine engine;

    Car(Engine engine) {
        this.engine = engine; // Receives existing Engine
    }

    void startCar() {
        engine.start();
    }
}

public class Main {
    public static void main(String[] args) {

        Engine engine = new Engine();

        Car car = new Car(engine);

        car.startCar();
    }
}
```

This is aggregation why because ?
- Here, the Engine is created independently and passed to the Car.

## Composition vs Aggregation

| Composition | Aggregation |
|---|---|
| Strong HAS-A relationship | Weak HAS-A relationship |
| Part's lifecycle is managed by the whole | Part can exist independently |
| Example: House and Room (conceptual ownership) | Example: Department and Employee |

## Static Keyword

The `static` keyword belongs to the class rather than individual objects.

```java
class Employee {

    static String company = "Infosys";

    int employeeId;
}
```

## Final Keyword

- Final variable – Cannot be reassigned after initialization.
- Final method – Cannot be overridden.
- Final class – Cannot be extended.

---

# 8. Quick Revision – Four Pillars

| OOPS Concept | Meaning | Java Implementation |
|---|---|---|
| Abstraction | Hide implementation details | Abstract class, Interface |
| Encapsulation | Protect and control data access | Private fields, Getters, Setters |
| Inheritance | Reuse parent class properties | extends, implements |
| Polymorphism | One name, multiple behaviours | Overloading, Overriding |

---

# 9. Interview Questions to Practice

1. What is OOPS? Explain its four pillars.
2. What is the difference between a class and an object?
3. What is the difference between abstraction and encapsulation?
4. What is the difference between an abstract class and an interface?
5. Why does Java not support multiple inheritance through classes?
6. What is the difference between method overloading and overriding?
7. What is runtime polymorphism?
8. What is dynamic method dispatch?
9. Can we override static methods?
10. Can constructors be inherited?
11. What is the difference between IS-A and HAS-A relationships?
12. What is the difference between composition and aggregation?
13. What is the use of `this` and `super`?
14. What is the difference between `final`, `finally` and `finalize()`?
15. What happens when a parent reference holds a child object?

**Preparation tip:** Practise writing the code for all four OOPS pillars without looking at the notes. Understanding the code is more important than memorising definitions.


# Java OOPS – Interview Questions and Answers

## 1. What is OOPS?

**Answer:**

OOPS stands for Object-Oriented Programming System. It is a programming paradigm based on classes and objects.

It helps us develop reusable, modular, maintainable and scalable applications.

Java supports four main OOPS principles:

1. Abstraction
2. Encapsulation
3. Inheritance
4. Polymorphism

---

## 2. What is the difference between a Class and an Object?

**Answer:**

A class is a blueprint or template that defines variables and methods, whereas an object is an instance of a class.

For example, Car is a class, and BMW or Audi are objects of that class.

A class defines the properties and behaviours, while an object represents an actual entity with state, behaviour and identity.

---

## 3. What is Abstraction?

**Answer:**

Abstraction is the process of hiding internal implementation details and exposing only the essential functionality to the user.

In Java, we achieve abstraction using abstract classes and interfaces.

For example, when we use an ATM, we can withdraw money without knowing the internal banking transaction implementation.

### Technical Example

```java
abstract class Payment {

    abstract void pay(double amount);
}

class UpiPayment extends Payment {

    @Override
    void pay(double amount) {
        System.out.println("Payment through UPI: " + amount);
    }
}
```

Here, the user knows what the payment operation does, but the implementation is provided by the child class.

---

## 4. What is Encapsulation?

**Answer:**

Encapsulation is the process of wrapping data and methods together into a single unit, which is a class.

It also restricts direct access to the data using access modifiers such as private.

We generally achieve encapsulation using private variables and public getter and setter methods.

For example, in a banking application, the account balance should not be modified directly. Instead, we provide controlled methods like deposit and withdraw.

### Technical Example

```java
class BankAccount {

    private double balance;

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }
}
```

**Benefits:**
- Data protection.
- Controlled access.
- Better maintainability.
- Improved code security.

---

## 5. What is Inheritance?

**Answer:**

Inheritance is an OOPS concept where one class acquires the properties and methods of another class.

It helps in code reusability and establishes an IS-A relationship.

In Java, we use the `extends` keyword for class inheritance and `implements` for implementing interfaces.

For example, Dog can inherit from Animal because a Dog IS-A Animal.

### Technical Example

```java
class Animal {

    void eat() {
        System.out.println("Eating");
    }
}

class Dog extends Animal {

    void bark() {
        System.out.println("Barking");
    }
}
```

Here, Dog can access the inherited `eat()` method from Animal.

---

## 6. What are the types of Inheritance in Java?

**Answer:**

Java supports the following inheritance types through classes:

1. Single inheritance – One child inherits one parent.
2. Multilevel inheritance – A class inherits from another derived class.
3. Hierarchical inheritance – Multiple child classes inherit from one parent.

Java does not support multiple inheritance through classes to avoid ambiguity, such as the diamond problem.

However, Java supports multiple inheritance of type through interfaces.

---

## 7. What is Polymorphism?

**Answer:**

Polymorphism means one name having multiple forms.

It allows the same method name or reference type to behave differently depending on the context.

Java supports two types of polymorphism:

1. Compile-time polymorphism – Method overloading.
2. Runtime polymorphism – Method overriding.

### Example

```java
class Animal {

    void sound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}
```

```java
Animal animal = new Dog();
animal.sound();
```

Output:

```text
Dog barks
```

Here, the parent reference holds a child object. The overridden method is selected at runtime based on the actual object type.

---

## 8. What is Method Overloading?

**Answer:**

Method overloading means having multiple methods with the same name but different parameter lists within a class.

The difference can be in the number, type or order of parameters.

It is an example of compile-time polymorphism because the compiler determines which method to invoke.

### Example

```java
class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}
```

**Important:** We cannot achieve method overloading by changing only the return type.

---

## 9. What is Method Overriding?

**Answer:**

Method overriding occurs when a child class provides its own implementation of a method already defined in its parent class.

The method should have the same signature, and the return type must be the same or covariant.

It is an example of runtime polymorphism.

### Example

```java
class Animal {

    void sound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}
```

The `@Override` annotation helps the compiler verify that the method correctly overrides a parent method.

---

## 10. Difference between Method Overloading and Method Overriding?

**Answer:**

Method overloading happens when multiple methods have the same name but different parameter lists.

Method overriding happens when a child class provides a different implementation of an inherited method.

Overloading is compile-time polymorphism, whereas overriding is runtime polymorphism.

| Overloading | Overriding |
|---|---|
| Same method name | Same method signature |
| Different parameters | Same parameters |
| Does not require inheritance | Requires inheritance or interface implementation |
| Compile-time polymorphism | Runtime polymorphism |
| Return type can differ if parameters differ | Same or covariant return type |

---

## 11. What is the difference between an Abstract Class and an Interface?

**Answer:**

An abstract class is used when we want to provide common state and behaviour to related classes.

An interface is used to define a contract that implementing classes must follow.

An abstract class can have constructors, instance variables, abstract methods and concrete methods.

An interface can have abstract, default, static and private methods. Its fields are implicitly public, static and final.

A Java class can extend only one class but can implement multiple interfaces.

---

## 12. Why does Java not support Multiple Inheritance through Classes?

**Answer:**

Java does not support multiple inheritance through classes mainly to avoid ambiguity and complexity.

For example, if two parent classes have the same method and a child class inherits both, the compiler would have ambiguity about which implementation to use.

This is commonly known as the Diamond Problem.

However, Java supports implementing multiple interfaces.

---

## 13. What is the difference between `this` and `super`?

**Answer:**

`this` refers to the current object, whereas `super` refers to the immediate parent class portion of the current object.

- `this()` invokes another constructor in the same class.
- `super()` invokes the parent class constructor.
- `this.variable` accesses the current class variable.
- `super.variable` accesses the parent class variable.
- `super.method()` invokes the parent class implementation.

---

## 14. Can we override a static method?

**Answer:**

No. Static methods cannot be overridden because they belong to the class rather than an individual object.

If a child class declares a static method with the same signature as the parent class, it is called method hiding, not overriding.

---

## 15. Can we override a private method?

**Answer:**

No. Private methods are not inherited by child classes, so they cannot be overridden.

A child class can declare a method with the same name, but it will be an independent method.

---

## 16. Can constructors be inherited or overridden?

**Answer:**

No. Constructors are not inherited and cannot be overridden.

However, constructors can be overloaded within the same class.

A child class constructor can invoke its parent class constructor using `super()`.

---

## 17. What is Dynamic Method Dispatch?

**Answer:**

Dynamic method dispatch is the mechanism by which the JVM determines at runtime which overridden method should execute.

It is the basis of runtime polymorphism.

### Example

```java
class Animal {

    void sound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

public class Main {

    public static void main(String[] args) {

        Animal animal = new Dog();

        animal.sound();
    }
}
```

Although the reference type is Animal, the actual object is Dog. Therefore, the Dog implementation executes.

---

## 18. What is the difference between IS-A and HAS-A relationships?

**Answer:**

IS-A represents inheritance, whereas HAS-A represents an association between two objects.

For example:

- Dog IS-A Animal – Inheritance.
- Car HAS-A Engine – Composition or aggregation.

IS-A is generally implemented using `extends` or `implements`, while HAS-A is implemented using object references.

---

## 19. What is Composition and Aggregation?

**Answer:**

Both represent HAS-A relationships.

Composition is a strong ownership relationship where the lifecycle of the part is generally controlled by the whole.

Aggregation is a weaker relationship where the associated object can exist independently.

For example:

- Composition: A house and its rooms (conceptual ownership).
- Aggregation: A department and its employees.

---

## 20. What is the difference between final, finally and finalize?

**Answer:**

- `final` is a keyword used to restrict modification, method overriding or class inheritance.
- `finally` is a block used with exception handling, generally for cleanup operations.
- `finalize()` was a method historically associated with garbage collection. It is deprecated and should not be used for resource cleanup.

---

# 10. Scenario-Based OOPS Interview Questions

## Scenario 1: What happens here?

```java
class Animal {

    void sound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {

}
```

```java
Animal animal = new Dog();
animal.sound();
```

**Answer:**

Output:

```text
Animal sound
```

The Dog class has not overridden the sound() method, so the inherited implementation from Animal executes.

## Scenario 2: Can a parent reference access child-specific methods?

```java
class Animal {

    void eat() {}
}

class Dog extends Animal {

    void bark() {}
}
```

```java
Animal animal = new Dog();

animal.eat();  // Valid
// animal.bark(); // Compile-time error
```

**Answer:**

The reference type determines which members are accessible at compile time.

Although the actual object is Dog, the Animal reference can directly access only the members available through Animal.

To access the Dog-specific method, we need a valid downcast:

```java
if (animal instanceof Dog dog) {
    dog.bark();
}
```
or like this below

```java
Dog dog = (Dog) animal;

dog.bark();
```

## Scenario 3: What is the output?

```java
class Parent {

    void display() {
        System.out.println("Parent");
    }
}

class Child extends Parent {

    @Override
    void display() {
        System.out.println("Child");
    }
}
```

```java
Parent obj = new Child();
obj.display();
```

**Answer:**

```text
Child
```

Because runtime polymorphism invokes the overridden implementation based on the actual object type.

---

# 11. Quick Interview Revision

| Question | Key Answer |
|---|---|
| What is OOPS? | Programming based on classes and objects |
| What is a class? | Blueprint of an object |
| What is an object? | Instance of a class |
| What is abstraction? | Hiding implementation details |
| What is encapsulation? | Data hiding and controlled access |
| What is inheritance? | Acquiring parent class properties |
| What is polymorphism? | One name, multiple forms |
| Method overloading? | Same name, different parameters |
| Method overriding? | Child provides a new implementation |
| Dynamic dispatch? | Runtime method selection |
| IS-A? | Inheritance relationship |
| HAS-A? | Object association |
| Interface? | Contract for implementing classes |
| Abstract class? | Partial abstraction with shared implementation |

---

# 12. Practical Advice for Interviews

For each OOPS question, follow this structure:

1. Start with the technical definition.
2. Explain why it is used.
3. Give a real-world example.
4. Write a small Java code example.
5. Explain the output.

**Important:** For experienced Java developers, interviewers often go beyond definitions. Be prepared to explain runtime polymorphism, method resolution, interfaces, abstract classes, access modifiers and real-world application design.