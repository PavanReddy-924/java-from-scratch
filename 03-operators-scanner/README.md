# Day 3: Operators and User Input

## What is an operator?
An operator performs an action on values (called operands).

```java
int sum = 10 + 5;   // + is the operator, 10 and 5 are operands
```

## Types of operators

### 1. Arithmetic
| Operator | Meaning | Example | Result |
|---|---|---|---|
| `+` | Add | `10 + 3` | 13 |
| `-` | Subtract | `10 - 3` | 7 |
| `*` | Multiply | `10 * 3` | 30 |
| `/` | Divide | `10 / 3` | 3 (int division) |
| `%` | Remainder (modulus) | `10 % 3` | 1 |

`10 / 3` gives `3` because both are `int`. Use `10 / 3.0` to get `3.333...`.

Real use of `%`: check even or odd (`n % 2 == 0`), or convert 130 minutes to hours and minutes (`130 / 60` = 2 hours, `130 % 60` = 10 minutes).

### 2. Relational (give `true` or `false`)
`==` `!=` `>` `<` `>=` `<=`

```java
int age = 25;
System.out.println(age >= 18);   // true
```
`=` assigns a value. `==` compares values.

### 3. Logical
| Operator | Meaning |
|---|---|
| `&&` | AND: true only if both are true |
| `\|\|` | OR: true if at least one is true |
| `!` | NOT: reverses the result |

```java
boolean eligible = (age >= 21) && (age <= 60);
```
`&&` and `||` are short-circuit: if the result is already known from the left side, the right side is not evaluated.

### 4. Assignment
`=` `+=` `-=` `*=` `/=` `%=`

```java
int total = 100;
total += 20;   // same as total = total + 20  -> 120
```

### 5. Increment and decrement
```java
int x = 5;
System.out.println(x++);   // prints 5, then x becomes 6 (post)
System.out.println(++x);   // x becomes 7, then prints 7 (pre)
```

### 6. Ternary
```java
String result = (marks >= 35) ? "Pass" : "Fail";
```

## Operator precedence (quick order)
1. `()` brackets
2. `++` `--` `!`
3. `*` `/` `%`
4. `+` `-`
5. `<` `>` `<=` `>=`
6. `==` `!=`
7. `&&`
8. `||`
9. `=` and compound assignment

When in doubt, use brackets. It also makes your code easier to read.

## Taking user input with Scanner
```java
import java.util.Scanner;

public class Demo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        System.out.print("Enter your salary: ");
        double salary = sc.nextDouble();

        System.out.println("Hello " + name + ", age " + age + ", salary " + salary);
        sc.close();
    }
}
```

| Method | Reads |
|---|---|
| `nextInt()` | int |
| `nextDouble()` | double |
| `nextLong()` | long |
| `next()` | one word (stops at space) |
| `nextLine()` | full line |
| `nextBoolean()` | boolean |

### The classic Scanner bug
If you call `nextInt()` and then `nextLine()`, the `nextLine()` appears to be skipped. `nextInt()` leaves the Enter key (newline) in the buffer, and `nextLine()` reads that empty leftover.

**Fix:** add an extra `sc.nextLine();` after `nextInt()` or `nextDouble()` to consume the leftover newline.

## Practice problem: Bank Loan Eligibility and Interest Calculator

**Scenario:** A bank clerk wants a console tool to quickly check if a customer can get a loan and what it will cost.

**Task:** Write `LoanCalculator.java` that takes these inputs from the user:
- Customer name (`String`)
- Age (`int`)
- Monthly salary (`double`)
- Loan amount (`double`)
- Interest rate per year in % (`double`)
- Loan duration in years (`int`)

Then calculate:
- Simple interest = (principal x rate x years) / 100
- Total repayable amount = principal + interest
- Monthly installment = total repayable / (years x 12)

Check eligibility. The customer is eligible only if **all** of these are true:
- Age is between 21 and 60 (inclusive)
- Monthly salary is at least 25000
- Monthly installment is not more than 40% of the monthly salary

Print the full summary and the eligibility result.

**Rules:**
- Use `Scanner` for all inputs.
- Use relational and logical operators for eligibility, stored in a `boolean`.
- Use the ternary operator to print "Eligible" or "Not Eligible".
- Show money with `printf` and 2 decimal places.

**Sample input:**
```
Name: Ravi
Age: 28
Salary: 50000
Loan amount: 300000
Rate: 10
Years: 3
```

**Expected output:**
```
========= LOAN SUMMARY =========
Customer        : Ravi
Loan amount     : 300000.00
Interest        : 90000.00
Total payable   : 390000.00
Monthly EMI     : 10833.33
Eligibility     : Eligible
================================
```

**Test it with these too:**
- Age 19, same other values: should be Not Eligible.
- Salary 20000: should be Not Eligible.
- Salary 25000, loan 300000 for 3 years: EMI is 10833.33, which is more than 40% of 25000 (10000), so Not Eligible.

**Bonus:**
1. Print the reason when not eligible (age, salary or EMI limit).
2. Convert the loan duration from years to months using `*` and print it.

## Common mistakes
- Using `=` instead of `==` in comparisons.
- Integer division giving the wrong interest (for example `rate / 100` when `rate` is an `int` gives 0). Use `100.0`.
- The `nextInt()` then `nextLine()` skipping bug.
- Writing `18 <= age <= 60`. Java doesn't allow chained comparisons, so use `age >= 18 && age <= 60`.
- Forgetting `import java.util.Scanner;`.

## Quick check
1. What is the value of `17 % 5`?
2. What is the difference between `x++` and `++x`?
3. Why does `int a = 7 / 2;` give `3`?
4. What is short-circuit evaluation?
5. Why does `nextLine()` get skipped after `nextInt()`?
