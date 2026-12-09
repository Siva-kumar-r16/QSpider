# Abstraction

**Date:** 09-12-2026

- Abstraction means showing an overview while hiding internal implementation details and showing functionality.
- In Java, we can perform abstraction using:
  1. Abstract methods
  2. Abstract classes
  3. Interfaces

## Abstract Method

- A method that does not have an implementation is known as an abstract method.
- It should be prefixed with the `abstract` modifier and end with a semicolon (`;`).

```java
abstract void test();
```

- We can declare an abstract method inside an abstract class or an interface.
- An abstract method cannot be `static`, `private`, or `final`.
- The concept of abstraction applies only to non-static members.

## Abstract Class

- An abstract class is an abstract component that can have both abstract methods and concrete methods.
- An abstract class is declared with the `abstract` keyword.
- We cannot create an object of an abstract class directly.
- We can access the properties of an abstract class through inheritance and method overriding.
- An abstract class is partially abstract and offers partial abstraction.
- We can create an object of the implementing subclass.
- Whenever a concrete class inherits from an abstract class, it must override the inherited abstract methods.

### Example: `Demo.java`

```java
package pec.sem_5.day12;

public abstract class Demo {

    // Abstract method
    abstract void test();

    // Concrete method
    void run() {
        System.out.println("Running");
    }

    public static void main(String[] args) {
        // Demo d = new Demo(); // Cannot create an object of an abstract class.
    }
}
```

### Example: `DemoImplementation.java`

```java
package pec.sem_5.day12;

public class DemoImplementation extends Demo {

    @Override
    void test() {
        System.out.println("Test is executing");
    }

    @Override
    void run() {
        System.out.println("Run is executing in the implementation");
    }

    public static void main(String[] args) {
        DemoImplementation d = new DemoImplementation();
        d.test();
        d.run();
    }
}
```

## Abstract Class Example: Document Export

### `Document.java`

```java
package pec.sem_5.day12;

public abstract class Document {
    public abstract void export();
}
```

### `Pdf.java`

```java
package pec.sem_5.day12;

class Pdf extends Document {

    @Override
    public void export() {
        System.out.println("Export through PDF");
    }
}
```

### `Excel.java`

```java
package pec.sem_5.day12;

public class Excel extends Document {

    @Override
    public void export() {
        System.out.println("Export through EXCEL");
    }
}
```

### `Word.java`

```java
package pec.sem_5.day12;

public class Word extends Document {

    @Override
    public void export() {
        System.out.println("Export through Word");
    }
}
```

### `MainClass.java`

```java
package pec.sem_5.day12;

public class MainClass {

    public static void main(String[] args) {
        Pdf p = new Pdf();
        Excel e = new Excel();
        Word w = new Word();

        p.export();
        e.export();
        w.export();
    }
}
```

## Interface

- `interface` is a keyword used to create an abstract component in Java.
- An interface is a pure abstract body and helps us achieve 100% abstraction.
- We cannot create an object of an interface.
- We can access the properties of an interface by creating an implementation class and overriding its abstract methods.
- Whenever a concrete class implements an interface, it must override the inherited abstract methods.
- A single class can provide an implementation for more than one interface at a time.

### Interface Members

**Allowed:**

- Public abstract non-static methods
- Public static final variables
- Public static methods (from JDK 8)

**Not allowed in the class notes:**

- Non-static variables
- Non-public abstract methods
- Non-public static methods
- Initializer blocks
- Constructors

### Example: `Sample.java`

```java
package pec.sem_5.day12;

public interface Sample {
    public abstract void test();
}
```

### Example: `SampleImpl.java`

```java
package pec.sem_5.day12;

public class SampleImpl implements Sample {

    @Override
    public void test() {
        System.out.println("Testing");
    }

    public static void main(String[] args) {
        SampleImpl s = new SampleImpl();
        s.test();
    }
}
```

### Implementing Multiple Interfaces

**`A.java`**

```java
package pec.sem_5.day12;

public interface A {
    void play();
}
```

**`B.java`**

```java
package pec.sem_5.day12;

public interface B {
    void stop();
}
```

**`C.java`**

```java
package pec.sem_5.day12;

public class C implements A, B {

    @Override
    public void play() {
        System.out.println("H");
    }

    @Override
    public void stop() {
        System.out.println("I");
    }

    public static void main(String[] args) {
        C c1 = new C();
        c1.play();
        c1.stop();
    }
}
```

## Difference Between an Abstract Class and an Interface

| Abstract Class | Interface |
|---|---|
| It is partially abstract. | It is a pure abstract body. |
| It is declared using the `abstract` keyword. | It is declared using the `interface` keyword. |
| There is no restriction on member functions. | Member functions are public and abstract. |
| It is extended using the `extends` keyword. | It is implemented using the `implements` keyword. |
| Multiple inheritance is not allowed through classes. | A class can implement more than one interface. |
