# Day 10 - Non-Primitive Type Casting

**Date:** 7 December 2026

## Non-Primitive Data Type Casting

1. Upcasting
2. Downcasting

The process of converting one non-primitive data type into another non-primitive data type is known as **non-primitive type casting**.

We can achieve non-primitive type casting only when there is an **is-a relationship**.

### Types of Non-Primitive Type Casting

1. Upcasting (implicit or explicit)
2. Downcasting

## Upcasting

- Upcasting is the concept of assigning an object reference of a subclass to a reference variable of its superclass.
- Inheritance is required to perform upcasting.
- We can achieve upcasting implicitly as well as explicitly.
- After upcasting, we cannot access the properties of the subclass through the superclass reference.

### Example

**Vehicle.java**

```java
public class Vehicle {
    void type() {
        System.out.println("Vehicle type");
    }
}
```

**Car.java**

```java
public class Car extends Vehicle {
    void start() {
        System.out.println("Car starts");
    }
}
```

**MainClass.java**

```java
public class MainClass {
    public static void main(String[] args) {
        Car c = new Car();
        Vehicle v = c; // Upcasting

        v.type();
        // v.start(); // Cannot access the subclass method through the superclass reference.

        c.start();
        c.type();
    }
}
```

## Downcasting

- Downcasting is the concept of assigning a reference variable of the superclass to a reference variable of the subclass.
- Downcasting is an explicit process that has to be done manually by the programmer by writing a casting statement.
- Upcasting is mandatory before downcasting.
- After downcasting, we can access the properties of the subclass.

### ClassCastException

A `ClassCastException` is an exception that might occur while downcasting.

We get a `ClassCastException` when we try to downcast a reference to a subclass type, but the object is not an instance of that subclass.

We can avoid a `ClassCastException` with the help of the `instanceof` keyword or operator.

### `instanceof` Operator

**Syntax:**

```java
operand1 instanceof operand2
```

- `operand1` is the reference variable.
- `operand2` is the class name.
- It is used to check whether an object is an instance of a class and returns a Boolean value.

### Example

```java
Vehicle v = new Car();

if (v instanceof Car) {
    Car c = (Car) v; // Downcasting
    c.start();
}
```

## Example Using `instanceof`

**Employee.java**

```java
public class Employee {
    String name;
}
```

**Developer.java**

```java
public class Developer extends Employee {
    String code;
}
```

**Tester.java**

```java
public class Tester extends Employee {
    String test;
}
```

**MainClass5.java**

```java
public class MainClass5 {
    public static void main(String[] args) {
        Employee e = new Tester();

        if (e instanceof Developer) {
            Developer d = (Developer) e;
            System.out.println(d.name);
            System.out.println(d.code);
        } else {
            System.out.println("Developer object is not there");
        }

        if (e instanceof Tester) {
            Tester t = (Tester) e;
            System.out.println(t.name);
            System.out.println(t.test);
        } else {
            System.out.println("Tester object is not there");
        }
    }
}
```
