# Java - Day 16

**Date:** Tuesday, 15 December 2026

## `hashCode()`

- `hashCode()` returns an integer hash code for an object.
- Hash codes are used by hash-based collections to organize objects.
- If two objects are equal according to `equals()`, they must return the same hash code.
- Different objects can have the same hash code.

### Example

```java
import java.util.Objects;

class Munch {
    int price;
    int quantity;

    Munch(int price, int quantity) {
        this.price = price;
        this.quantity = quantity;
    }

    @Override
    public int hashCode() {
        return Objects.hash(price, quantity);
    }
}
```

## String

- `String` is a predefined class in the `java.lang` package.
- A string is a sequence of characters and can represent text data.
- A `String` is an object.
- The `String` class has been available since JDK 1.0.

### String Literals and the String Pool

When a string literal is used, Java creates or reuses the matching object in the string pool.

```java
String s1 = "Hello";
String s2 = "Hello";
```

If the same literal is already in the pool, Java reuses its reference.

### Creating a String with `new`

```java
String s = new String("Hello");
```

Using `new` creates a new `String` object in the heap, separate from the pooled literal.

### Common String Methods

#### `toUpperCase()`

Converts all characters in the string to uppercase.

#### `toLowerCase()`

Converts all characters in the string to lowercase.

#### `charAt(int index)`

Returns the character at the specified index.

```java
String s = "Hello";
System.out.println(s.charAt(2)); // l
```

#### `indexOf()` and `lastIndexOf()`

- `indexOf()` returns the index of the first occurrence of a character or substring.
- `lastIndexOf()` returns the index of the last occurrence of a character or substring.
- Both return `-1` if the requested character or substring is not found.

#### `substring(int beginIndex)` and `substring(int beginIndex, int endIndex)`

Returns part of a string. The begin index is included; the end index is excluded.

#### `split(String regex)`

Splits a string around matches of the given regular expression and returns a string array.

#### `equalsIgnoreCase(String anotherString)`

Compares two strings without considering uppercase and lowercase differences.
