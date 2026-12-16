# Java - Day 15

**Date:** Friday, 11 December 2026

## Default Method in an Interface

We can create a `default` method inside an interface.

```java
interface Sample {
    default void test() {
        System.out.println("Testing");
    }
}
```

## `Object` Class

- `Object` is a predefined class in the `java.lang` package.
- It has been available since JDK 1.0.
- It is the superclass of most Java classes. Every class is a direct or indirect child of `Object`.
- It is a concrete class that contains concrete methods.

### Methods of the `Object` Class

1. `public String toString()`
2. `public boolean equals(Object obj)`
3. `public int hashCode()`
4. `protected Object clone() throws CloneNotSupportedException`
5. `protected void finalize() throws Throwable`
6. `public final void wait() throws InterruptedException`
7. `public final void wait(long timeoutMillis) throws InterruptedException`
8. `public final void wait(long timeoutMillis, int nanos) throws InterruptedException`
9. `public final void notify()`
10. `public final void notifyAll()`
11. `public final Class<?> getClass()`

### `toString()`

- The return type of `toString()` is `String`.
- The default implementation returns a string representation of the object.
- We can override `toString()` to return the object's state in a readable format.
- When an object reference is printed, Java calls `toString()` implicitly.

```java
class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Name is " + name + ", ID is " + id;
    }
}
```

### `equals(Object obj)`

- `equals()` compares the current object with another object.
- The default implementation compares object references, like `==`.
- We can override `equals()` to compare object properties.

```java
class Bottle {
    int quantity;
    double price;

    Bottle(int quantity, double price) {
        this.quantity = quantity;
        this.price = price;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Bottle)) {
            return false;
        }
        Bottle other = (Bottle) obj;
        return this.quantity == other.quantity
                && Double.compare(this.price, other.price) == 0;
    }
}
```

`==` compares references for objects. An overridden `equals()` can compare their property values.
