# Java - Day 17

**Date:** Wednesday, 16 December 2026

## More String Methods

### `startsWith(String prefix)`

Returns `true` if the string starts with the specified prefix.

### `endsWith(String suffix)`

Returns `true` if the string ends with the specified suffix.

### `strip()`, `stripLeading()`, and `stripTrailing()`

- `strip()` removes whitespace from the beginning and end of a string.
- `stripLeading()` removes whitespace from the beginning.
- `stripTrailing()` removes whitespace from the end.

These methods were added in Java 11.

### `toCharArray()`

Converts a string to a character array.

```java
String s = "Panimalar";
char[] characters = s.toCharArray();

for (int i = 0; i < characters.length; i++) {
    System.out.println(characters[i]);
}
```

### `length()`

Returns the number of characters in the string.

### `isBlank()`

Returns `true` if the string is empty or contains only whitespace; otherwise, it returns `false`.

## String Immutability

A `String` is immutable in Java. Once a string object is created, its value cannot be changed. Operations that appear to modify a string create or return another string instead.

```java
String s = "Hello";
s = s + " world";
```

The original `"Hello"` string is unchanged; `s` refers to the resulting string `"Hello world"`.

## `StringBuffer` and `StringBuilder`

- Both are mutable classes in the `java.lang` package.
- Both can be used to modify character sequences without creating a new object for every change.
- Both are final classes.
- They are created using constructors, such as `new StringBuilder()` or `new StringBuffer()`.

| Property | `String` | `StringBuilder` | `StringBuffer` |
|---|---|---|---|
| Mutable | No | Yes | Yes |
| Synchronized | No | No | Yes |
| Thread-safe for shared mutation | Yes, because it is immutable | No | Yes |
| Main use | Fixed text | Mutable text in a single thread | Mutable text shared across threads |

`StringBuffer` is synchronized and thread-safe. `StringBuilder` is not synchronized and is generally faster when used by one thread.

## Count Characters Except Spaces

```java
public class CountCharacters {
    public static void main(String[] args) {
        String s = "Hello";
        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != ' ') {
                count++;
            }
        }

        System.out.println(count);
    }
}
```

**Output:** `5`
