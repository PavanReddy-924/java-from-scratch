# Day 7: Methods

## Why methods?
So far, all your code sits inside `main`. As programs grow, that becomes long and messy. A **method** is a named block of code you write once and call whenever you need it.

Benefits:
- **Reuse**: write once, use many times.
- **Readability**: `calculateGst(amount)` is clearer than 5 lines of math.
- **Easier fixing**: change the logic in one place.

You've already used methods: `System.out.println()`, `sc.nextInt()`, `Arrays.sort()`.

## Syntax
```java
returnType methodName(parameters) {
    // body
    return value;      // only if returnType is not void
}
```

```java
public static int add(int a, int b) {
    return a + b;
}
```

Calling it:
```java
int result = add(10, 20);     // 30
```

- `public static`: for now, write `static` on your methods so `main` can call them directly (you'll understand why in the OOP topic).
- `int` before the name: the type of value the method **returns**.
- `a`, `b`: **parameters** (inputs the method receives).
- `10`, `20`: **arguments** (the actual values you pass when calling).

## Types of methods
```java
// 1. No parameters, no return value
static void greet() {
    System.out.println("Welcome!");
}

// 2. Parameters, no return value
static void greet(String name) {
    System.out.println("Welcome, " + name);
}

// 3. No parameters, returns a value
static int getMaxMarks() {
    return 100;
}

// 4. Parameters and a return value
static double calculateGst(double amount) {
    return amount * 5 / 100;
}
```

## `void` vs returning a value
- `void`: does something (like printing) and gives nothing back.
- A return type: gives a result back, which you can store or use.

```java
double gst = calculateGst(342);    // works, it returns a value
```
You can't write `double x = greet();` if `greet` is `void`.

`return` also ends the method immediately:
```java
static boolean isEven(int n) {
    if (n % 2 == 0) {
        return true;
    }
    return false;
}
```
Every path in a non-void method must return something, or the code won't compile.

## Method overloading
Several methods can share a **name** if their **parameters differ** (number or type).

```java
static double calculateGst(double amount) {
    return amount * 5 / 100;               // default 5%
}

static double calculateGst(double amount, double rate) {
    return amount * rate / 100;            // custom rate
}
```
Java picks the right one from the arguments you pass. Changing only the return type is **not** overloading.

## Pass by value
Java copies the argument into the parameter.

```java
static void change(int x) {
    x = 99;
}

int a = 10;
change(a);
System.out.println(a);    // still 10
```

**Arrays are different in effect.** The method receives a copy of the *reference*, so it can change the original array's elements:
```java
static void zeroFirst(int[] arr) {
    arr[0] = 0;
}

int[] marks = {78, 92};
zeroFirst(marks);
System.out.println(marks[0]);    // 0
```
This is the same idea as `b = a` for arrays on Day 6.

## Passing and returning arrays
```java
static int findMax(int[] arr) {
    int max = arr[0];
    for (int v : arr) {
        if (v > max) max = v;
    }
    return max;
}
```

## Scope
A variable exists only inside the `{ }` where it's declared.
```java
static void test() {
    int x = 5;
}
// x is not visible in main or anywhere else
```
To share data between methods, pass it as a parameter or return it.

## Recursion (a quick preview)
A method that calls itself. It needs a **base case** to stop.
```java
static int factorial(int n) {
    if (n <= 1) return 1;          // base case
    return n * factorial(n - 1);   // calls itself
}
```
Without the base case, you get a `StackOverflowError`. You'll use recursion properly later.

## Writing good methods
- One method, one job.
- Use verbs for names: `calculateTotal`, `printBill`, `isValid`.
- Keep `main` short. It should read like a list of steps.

## Practice problem: Restaurant Bill Generator

**Scenario:** A small restaurant wants a console billing tool. Every job should be its own method, and `main` should only call them in order.

**Menu (use two parallel arrays):**
```java
String[] items  = {"Idli", "Dosa", "Biryani", "Tea", "Coffee"};
double[] prices = {40, 60, 180, 15, 25};
```

**Task:** Write `RestaurantBill.java` with these methods.

| Method | What it does |
|---|---|
| `void showMenu(String[] items, double[] prices)` | Prints the numbered menu |
| `int readChoice(Scanner sc, int max)` | Asks for an item number 1 to `max` and keeps asking until valid, then returns it |
| `int readQuantity(Scanner sc)` | Asks for the quantity (must be 1 or more), keeps asking until valid, returns it |
| `double calculateLineTotal(double price, int quantity)` | Returns price x quantity |
| `double calculateDiscount(double subtotal)` | Returns 10% of the subtotal if it is 300 or more, else 0 |
| `double calculateGst(double amount)` | Returns 5% of the amount |
| `double calculateGst(double amount, double rate)` | **Overloaded**: returns the amount x rate / 100 |
| `void printBill(...)` | Prints the final bill (you decide the parameters) |

**How the program works:**
1. Show the menu.
2. Let the user order items repeatedly: item number, then quantity. After each, ask "Add more? (y/n)".
3. Keep the order in an int[] quantities array with one slot per menu item (new int[items.length]). When the user orders item number choice, add to quantities[choice - 1]. This works even though you don't know how many orders will come, and ordering the same item twice just adds to its slot.
4. Calculate: subtotal, discount, amount after discount, GST on the discounted amount, and the final amount.
5. Print the bill.

**Rules:**
- No calculation logic inside `main`. Only method calls.
- Use `printf` for money with 2 decimal places.
- Use the overloaded `calculateGst` in at least one place (for example, a bonus with a different rate).
- Make every method do **one** job.

**Sample order:** Dosa x2, Biryani x1, Tea x2, Coffee x2

**Sample input (what the user types):**
```
========== MENU ==========
1. Idli       40.00
2. Dosa       60.00
3. Biryani   180.00
4. Tea        15.00
5. Coffee     25.00

Item number: 2
Quantity: 2
Add more? (y/n): y
Item number: 3
Quantity: 1
Add more? (y/n): y
Item number: 4
Quantity: 2
Add more? (y/n): y
Item number: 5
Quantity: 2
Add more? (y/n): n
```

**Sample input with invalid entries (your program should handle this):**
```
Item number: 9
Invalid choice. Enter 1-5: 2
Quantity: 0
Quantity must be 1 or more. Enter again: 3
Add more? (y/n): n
```
Item 2 (Dosa) x 3 gives a line total of 180.00 and a subtotal of 180.00. That's below 300, so no discount applies. GST is 9.00 and the total is 189.00.

**Expected output (for the first sample order):**
```
========== RESTAURANT BILL ==========
Dosa      x 2 : 120.00
Biryani   x 1 : 180.00
Tea       x 2 :  30.00
Coffee    x 2 :  50.00
-------------------------------------
Subtotal      : 380.00
Discount (10%): 38.00
After discount: 342.00
GST (5%)      : 17.10
Total payable : 359.10
=====================================
```

**Test it with these too:**
- A small order: Dosa x1 and Tea x1. The subtotal is 75, so there is **no discount**, GST is 3.75 and the total is 78.75.
- Biryani x2: the subtotal is 360, the discount is 36.00, GST is 16.20 and the total is 340.20.
- An item number of 0 or 6 (should ask again).
- A quantity of 0 or -2 (should ask again).
- Ordering the same item twice in one session (your bill should still be correct).

**Bonus:**
1. Add a `static boolean isValidChoice(int choice, int max)` and use it inside `readChoice`.
2. Add a method that returns the **most expensive item name** from the menu arrays.
3. Add a method that prints the menu sorted by price (sort a copy, don't change the original).

## Common mistakes
- Forgetting `static` on a method called from `main`.
- Forgetting `return` in a non-void method, or returning the wrong type.
- Writing code after a `return` statement (it will never run).
- Passing arguments in the wrong order or the wrong number.
- Expecting a method to change a primitive argument (it can't, because Java passes by value).
- Putting every calculation back in `main` because it feels quicker.
- Recursion without a base case.

## Quick check
1. What is the difference between a parameter and an argument?
2. What does `void` mean?
3. Is `int add(int a, int b)` and `double add(int a, int b)` a valid overload? Why or why not?
4. Why does `change(a)` not change `a` for an `int`, but `zeroFirst(arr)` changes the array?
5. What happens if a recursive method has no base case?
