# Day 4: Conditional Statements

## Why conditionals?
Programs need to make decisions. Conditional statements run different code depending on whether a condition is `true` or `false`.

## 1. `if`
```java
int age = 20;
if (age >= 18) {
    System.out.println("You can vote");
}
```
The condition must be a `boolean` expression. Unlike some languages, `if (1)` is not allowed in Java.

## 2. `if-else`
```java
if (marks >= 35) {
    System.out.println("Pass");
} else {
    System.out.println("Fail");
}
```

## 3. `else-if` ladder
Use it when there are more than two outcomes. Java checks top to bottom and runs the **first** true block only.

```java
if (marks >= 90) {
    System.out.println("Grade A+");
} else if (marks >= 75) {
    System.out.println("Grade A");
} else if (marks >= 60) {
    System.out.println("Grade B");
} else if (marks >= 35) {
    System.out.println("Grade C");
} else {
    System.out.println("Fail");
}
```
Order matters. If you check `marks >= 35` first, every passing student gets Grade C.

## 4. Nested `if`
An `if` inside another `if`.
```java
if (age >= 18) {
    if (hasVoterId) {
        System.out.println("Can vote");
    } else {
        System.out.println("Apply for a voter ID first");
    }
}
```
Too much nesting is hard to read. Often `&&` does the same job: `if (age >= 18 && hasVoterId)`.

## 5. `switch`
Use it when you compare **one variable against fixed values**.

```java
int day = 3;
switch (day) {
    case 1:
        System.out.println("Monday");
        break;
    case 2:
        System.out.println("Tuesday");
        break;
    case 3:
        System.out.println("Wednesday");
        break;
    default:
        System.out.println("Other day");
}
```

### Fall-through
If you forget `break`, execution continues into the next case.
```java
case 6:
case 7:
    System.out.println("Weekend");   // both 6 and 7 reach here
    break;
```
This is useful when done on purpose (grouping cases), and a bug when it isn't.

### What can `switch` work on?
`int`, `char`, `byte`, `short`, `String` (Java 7+), `enum`. It does **not** work on `double`, `long` or `boolean`.

```java
String role = "admin";
switch (role) {
    case "admin": System.out.println("Full access"); break;
    case "user":  System.out.println("Limited access"); break;
    default:      System.out.println("No access");
}
```

### Enhanced switch (Java 14+)
No `break`, no fall-through, and it can return a value.
```java
String dayType = switch (day) {
    case 1, 2, 3, 4, 5 -> "Weekday";
    case 6, 7 -> "Weekend";
    default -> "Invalid day";
};
```
Check your Java version with `java -version`. If it's below 14, use the classic form.

## `if-else` or `switch`?
| Use `if-else` for | Use `switch` for |
|---|---|
| Ranges (`marks >= 75`) | Fixed values (`day == 3`) |
| Complex conditions with `&&` / `||` | One variable, many options |
| `double` or `boolean` checks | `int`, `char`, `String`, `enum` |

## Practice problem: Movie Ticket Booking

**Scenario:** A theatre counter wants a console program to calculate the ticket price for a customer.

**Task:** Write `MovieTicket.java` that takes these inputs:
- Customer name (`String`)
- Age (`int`)
- Day of the week (`int`, 1 = Monday ... 7 = Sunday)
- Seat type (`int`: 1 = Silver, 2 = Gold, 3 = Platinum)
- Number of tickets (`int`)

**Base price per ticket (use `switch` on seat type):**
- Silver: 150
- Gold: 250
- Platinum: 400

**Rules (use `if-else`):**
- Age below 5: free (0 price)
- Age 5 to 12: 50% off
- Age 60 and above: 30% off
- Everyone else: full price
- Tuesday (day 2): extra 20% off on the final amount (offer day)
- Saturday and Sunday (days 6 and 7): add a Rs.50 surcharge per ticket (use grouped `case`)
- Invalid seat type, day, or age: print an error message and stop

**Calculation order:**
1. Base price from seat type
2. Apply age discount
3. Add surcharge per ticket if weekend
4. Multiply by the number of tickets
5. Apply the Tuesday offer on the total if applicable

**Sample input:**
```
Name: Ravi
Age: 65
Day: 6
Seat: 2 (Gold)
Tickets: 2
```

**Calculation:**
- Base = 250, senior discount 30% gives 175
- Weekend surcharge +50 gives 225 per ticket
- 2 tickets gives 450

**Expected output:**
```
========= TICKET SUMMARY =========
Customer   : Ravi
Seat type  : Gold
Day        : Saturday
Tickets    : 2
Total      : 450.00
==================================
```

**Test it with these too:**
- Age 4, any seat: total should be 0 for the ticket price (surcharge still applies on weekends. Decide how you want to handle it and mention it in your notes).
- Age 30, Tuesday, Silver, 4 tickets: 150 x 4 = 600, minus 20% = 480.
- Seat type 5: should show "Invalid seat type".
- Day 9: should show "Invalid day".

**Bonus:**
1. Use the enhanced `switch` to print the day name.
2. Add a `boolean isStudent` input and give 10% off on top of other discounts (think about which order is fair).

## Common mistakes
- Using `=` instead of `==` inside `if`.
- Putting a semicolon right after the condition: `if (x > 5);` makes the `if` do nothing.
- Forgetting `break` in classic `switch` and getting fall-through.
- Comparing strings with `==` instead of `.equals()`. Use `name.equals("admin")`.
- Wrong order in an else-if ladder.
- Leaving out braces for one-line `if`, then adding a second line that is not actually inside it.

## Quick check
1. What happens in a `switch` if you forget `break`?
2. Why is `if (a = 5)` an error in Java?
3. Which data types are not allowed in `switch`?
4. Why should you compare Strings with `.equals()` and not `==`?
5. In an else-if ladder, if two conditions are true, how many blocks run?
