# Day 5: Loops

## Why loops?
A loop repeats a block of code. Without loops, printing numbers 1 to 100 would take 100 lines.

## 1. `for` loop
Use it when you **know how many times** to repeat.

```java
for (int i = 1; i <= 5; i++) {
    System.out.println(i);
}
```
Three parts: `initialization; condition; update`.

1. `int i = 1` runs once at the start.
2. `i <= 5` is checked before every round.
3. `i++` runs after every round.

Counting down and skipping:
```java
for (int i = 10; i >= 1; i--) { ... }     // 10 to 1
for (int i = 0; i <= 20; i += 5) { ... }  // 0, 5, 10, 15, 20
```

## 2. `while` loop
Use it when you **don't know how many times**, and want to repeat until a condition fails. The condition is checked **before** each round, so the body may run zero times.

```java
int n = 12345;
int count = 0;
while (n > 0) {
    n = n / 10;
    count++;
}
System.out.println("Digits: " + count);   // 5
```

## 3. `do-while` loop
The body runs **at least once**, and the condition is checked **after**. Perfect for menus.

```java
int choice;
do {
    System.out.println("1. Continue  0. Exit");
    choice = sc.nextInt();
} while (choice != 0);
```
Note the semicolon after `while (...)`.

## `for` vs `while` vs `do-while`
| Loop | Condition checked | Runs at least once? | Best for |
|---|---|---|---|
| `for` | Before | No | Known number of repeats |
| `while` | Before | No | Repeat until something happens |
| `do-while` | After | Yes | Menus, "try again" prompts |

## `break` and `continue`
- `break` exits the loop immediately.
- `continue` skips the rest of the current round and goes to the next one.

```java
for (int i = 1; i <= 10; i++) {
    if (i == 5) continue;    // skips 5
    if (i == 8) break;       // stops at 8
    System.out.print(i + " ");
}
// Output: 1 2 3 4 6 7
```

## Nested loops
A loop inside a loop. The inner loop finishes fully for every single round of the outer loop.

```java
for (int row = 1; row <= 4; row++) {
    for (int col = 1; col <= row; col++) {
        System.out.print("* ");
    }
    System.out.println();
}
```
Output:
```
* 
* * 
* * * 
* * * * 
```
Pattern printing is a favourite in interviews and online tests. The trick is to ask yourself: how many things do I print on row 1, row 2, row 3? Then connect that to the outer variable.

## Infinite loops
```java
while (true) {
    // runs forever unless you break
}
```
Used on purpose in menus and servers, and by mistake when you forget the update (`i++`). In the console, stop one with `Ctrl + C`.

## Common patterns you will use again and again
```java
// sum of 1 to n
int sum = 0;
for (int i = 1; i <= n; i++) sum += i;

// factorial
long fact = 1;
for (int i = 2; i <= n; i++) fact *= i;

// reverse a number
int rev = 0;
while (n > 0) {
    rev = rev * 10 + n % 10;
    n /= 10;
}
```

## Practice problem: ATM Simulator

**Scenario:** A bank wants a console demo of an ATM.

**Task:** Write `ATM.java` with these parts.

**Part 1: PIN check (use a `for` or `while` loop)**
- Store a correct PIN in the program (for example, 4321).
- The user gets a maximum of **3 attempts** to enter the PIN.
- After 3 wrong attempts, print "Card blocked" and exit the program.
- On a correct PIN, print "Welcome" and continue.

**Part 2: Menu (use a `do-while` loop)**
```
1. Check balance
2. Deposit
3. Withdraw
4. Exit
```
The menu keeps repeating until the user chooses 4.

**Rules for each option:**
- Starting balance: 10000.
- **Deposit:** amount must be greater than 0.
- **Withdraw:** amount must be a multiple of 100, at most 20000 per transaction, and not more than the balance. Otherwise print a clear reason and do not change the balance.
- **Invalid menu choice:** print "Invalid option" and show the menu again.
- Keep count of successful transactions (deposits and withdrawals), and print the count and final balance when the user exits.

**Use of `break` / `continue`:**
- Use `break` when the PIN is correct inside your attempts loop, or `continue` where it helps in your own design.

**Sample session:**
```
Enter PIN: 1111
Wrong PIN. Attempts left: 2
Enter PIN: 4321
Welcome!

1. Check balance  2. Deposit  3. Withdraw  4. Exit
Choice: 3
Amount: 2500
Withdrawn 2500. New balance: 7500.00

Choice: 3
Amount: 550
Amount must be a multiple of 100.

Choice: 2
Amount: 1000
Deposited 1000. New balance: 8500.00

Choice: 4
Thank you! Transactions: 2, Final balance: 8500.00
```

**Test it with these too:**
- Three wrong PINs in a row: should block the card.
- Withdraw 20100: more than the limit.
- Withdraw an amount higher than the balance.
- Deposit -500 or 0.
- Menu choice 9.

**Bonus (do any one):**
1. Print a multiplication table for a number the user enters, using a `for` loop.
2. Print this pattern for any `n` the user enters (shown for n = 4):
```
1
1 2
1 2 3
1 2 3 4
```
3. Check if a number is prime using a loop and `break`.

## Common mistakes
- Forgetting the update (`i++`) and creating an infinite loop.
- Off-by-one errors: `i < 5` runs 5 times starting from 0, `i <= 5` runs 6 times.
- A semicolon right after `for (...)` or `while (...)`: `for (...);` makes the loop do nothing.
- Declaring the loop variable inside the loop and trying to use it outside.
- Using `nextInt()` in a loop followed by `nextLine()`, and hitting the Scanner newline bug from Day 3.
- Modifying the loop variable inside the body by accident.

## Quick check
1. What is the difference between `while` and `do-while`?
2. What is the output of `for (int i = 0; i < 3; i++) System.out.print(i);`?
3. What is the difference between `break` and `continue`?
4. How many times does the inner loop body run in a nested loop where outer = 4 and inner = 5?
5. How can you stop an infinite loop in the terminal?
