# 📘 Java Strings & StringBuilder

This repository contains programs and concepts related to **Strings** and **StringBuilder** in Java.

---

## 🔹 What is a String?

A **String** in Java is a sequence of characters enclosed in double quotes (`" "`).  
- Strings in Java are **immutable** (cannot be changed after creation).  
- They are objects of the `String` class, not primitive types.

Example:
```java
String name = "Ibraheem";
System.out.println("Hello, " + name);
```
# 🔹 Common String Methods in Java

| Method | Description | Example |
|--------|-------------|---------|
| `length()` | Returns length of the string | `"hello".length()` → `5` |
| `charAt(index)` | Returns character at the given index | `"hello".charAt(1)` → `'e'` |
| `concat(str)` / `+` | Concatenates two strings | `"Hello".concat(" World")` → `"Hello World"` |
| `substring(begin, end)` | Extracts part of the string | `"Hello".substring(1, 4)` → `"ell"` |
| `compareTo(str)` | Compares two strings lexicographically | `"apple".compareTo("banana")` → `-1` |

# 🔹 StringBuilder in Java

Unlike **String**, `StringBuilder` is **mutable**, meaning its content can be modified without creating a new object.  
It is also more **efficient** when performing lots of string modifications.

---

## 🔹 Common StringBuilder Methods

| Method | Description | Example |
|--------|-------------|---------|
| `append(str)` | Adds text at the end | `new StringBuilder("Hello").append(" World") → "Hello World"` |
| `insert(offset, str)` | Inserts text at the given index | `new StringBuilder("Hello").insert(1, "i") → "Hiello"` |
| `delete(start, end)` | Removes characters between indexes | `new StringBuilder("Hello").delete(1, 3) → "Ho"` |
| `setCharAt(index, ch)` | Replaces a character at a given index | `StringBuilder sb = new StringBuilder("Hello"); sb.setCharAt(0, 'Y'); → "Yello"` |
| `reverse()` | Reverses the string | `new StringBuilder("Hello").reverse() → "olleH"` |

---

