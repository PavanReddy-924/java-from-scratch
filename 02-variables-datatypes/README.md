# Day 2: Variables and Data Types

## What is a variable?
A variable is a named space in memory that stores a value. In Java, you must declare the **type** before using it.

```java
int age = 22;
String name = "Ravi";
```

Syntax: `dataType variableName = value;`

## Data types in Java
Java has two categories:

### 1. Primitive types (store the value directly)
| Type | Size | Example | Used for |
|---|---|---|---|
| `byte` | 1 byte | `byte b = 100;` | Small numbers (-128 to 127) |
| `short` | 2 bytes | `short s = 5000;` | Small-to-medium whole numbers |
| `int` | 4 bytes | `int units = 160;` | Whole numbers (most common) |
| `long` | 8 bytes | `long phone = 9876543210L;` | Very large whole numbers |
| `float` | 4 bytes | `float f = 6.5f;` | Decimals (less precise) |
| `double` | 8 bytes | `double rate = 6.50;` | Decimals (default choice) |
| `char` | 2 bytes | `char grade = 'A';` | A single character |
| `boolean` | 1 bit (JVM dependent) | `boolean paid = true;` | `true` or `false` |

### 2. Non-primitive (reference) types
Examples: `String`, arrays, classes. They store a **reference** to an object, not the value itself.

```java
String city = "Chirala";
```

`String` starts with a capital S because it is a class, not a primitive.

## Rules for naming variables
- Can contain letters, digits, `_` and `$`.
- Cannot start with a digit.
- Cannot be a keyword (`int`, `class`, `for`...).
- Case-sensitive: `age` and `Age` are different.
- Convention: **camelCase**, like `previousReading`.

## Declaring, initializing, and constants
```java
int count;            // declaration
count = 10;           // initialization
int total = 50;       // both together

final double PI = 3.14;   // constant, cannot be changed
```
Constants are written in UPPER_CASE by convention.

## Type casting
**Widening (automatic):** smaller to larger type.
```java
int a = 10;
double b = a;      // 10.0
```

**Narrowing (manual):** larger to smaller type, may lose data.
```java
double x = 9.78;
int y = (int) x;   // 9 (decimal part is cut, not rounded)
```

## Two things that trip people up
```java
long phone = 9876543210;    // error: needs L at the end
float price = 6.5;          // error: decimals are double by default, use 6.5f
```

## Printing variables
```java
System.out.println("Name: " + name);
System.out.println("Units: " + units);
```
`+` with a String joins (concatenates) values.

You can also use `printf` for formatting:
```java
System.out.printf("Total: %.2f%n", total);   // 2 decimal places
```

## Practice problem: Electricity Bill Summary

**Scenario:** An electricity board wants a simple program that prints a customer's bill.

**Task:** Write `ElectricityBill.java` that stores:
- Customer name (`String`)
- Meter number (`long`)
- Previous reading (`int`)
- Current reading (`int`)
- Rate per unit (`double`)

Then calculate:
- Units used = current reading - previous reading
- Bill amount = units used x rate per unit

Print a neat receipt.

**Rules:**
- Make the rate per unit a `final` constant.
- Use `printf` to show the amount with 2 decimal places.
- Use proper camelCase names.

**Sample values:** previous = 1250, current = 1410, rate = 6.50

**Expected output:**
```
========== ELECTRICITY BILL ==========
Customer      : <name>
Meter No      : <meter number>
Previous      : 1250
Current       : 1410
Units used    : 160
Rate per unit : 6.50
Total amount  : 1040.00
======================================
```

**Bonus:**
1. Add a `boolean paid` variable and print "Paid" or "Pending" (use a conditional expression `paid ? "Paid" : "Pending"`).
2. Add a fixed charge of 50 and print the final amount.

## Common mistakes
- Forgetting `L` for long values and `f` for float values.
- Writing `string` instead of `String`.
- Using a variable before assigning a value to it.
- Integer division: `5 / 2` gives `2`, not `2.5`. Use `5 / 2.0` to get a decimal.
- Trying to change a `final` variable.

## Quick check
1. What is the difference between `int` and `Integer`? (Hint: primitive vs class)
2. What is the output of `(int) 9.99`?
3. Why is `String` not a primitive type?
4. Why does `float f = 3.5;` give an error?
