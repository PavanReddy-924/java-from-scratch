# Day 6: Arrays

## Why arrays?
To store marks of 60 students, you don't want 60 separate variables. An array stores **many values of the same type** under one name.

```java
int[] marks = new int[5];
```

## Key facts
- All elements have the **same type**.
- The size is **fixed** once created.
- Elements are stored in order, and accessed by an **index starting at 0**.
- The last index is `length - 1`.

## Creating arrays
```java
// 1. declare + allocate, values filled with defaults
int[] marks = new int[5];

// 2. declare + initialize
int[] marks = {78, 92, 65, 45, 88};

// 3. with new
int[] marks = new int[]{78, 92, 65, 45, 88};
```

### Default values
| Type | Default |
|---|---|
| `int`, `long`, `short`, `byte` | 0 |
| `double`, `float` | 0.0 |
| `boolean` | false |
| `char` | `'\u0000'` (empty char) |
| `String` and other objects | `null` |

## Accessing and changing elements
```java
System.out.println(marks[0]);   // 78
marks[3] = 50;                  // change the 4th element
System.out.println(marks.length);   // 5
```
`length` for arrays has **no brackets**. For Strings it is `length()` with brackets.

## Looping through an array
```java
// classic for loop (when you need the index)
for (int i = 0; i < marks.length; i++) {
    System.out.println("Student " + (i + 1) + ": " + marks[i]);
}

// for-each (when you only need the values)
for (int m : marks) {
    System.out.println(m);
}
```

## Taking input into an array
```java
Scanner sc = new Scanner(System.in);
System.out.print("How many students? ");
int n = sc.nextInt();
int[] marks = new int[n];

for (int i = 0; i < n; i++) {
    System.out.print("Marks of student " + (i + 1) + ": ");
    marks[i] = sc.nextInt();
}
```
The size can come from user input, but it's still fixed after creation.

## Common patterns
```java
// sum and average
int sum = 0;
for (int m : marks) sum += m;
double avg = (double) sum / marks.length;

// maximum
int max = marks[0];
for (int m : marks) {
    if (m > max) max = m;
}

// linear search
int target = 65;
int position = -1;
for (int i = 0; i < marks.length; i++) {
    if (marks[i] == target) {
        position = i;
        break;
    }
}
```
Start `max` with `marks[0]`, not `0`. Otherwise negative numbers break it.

## The `Arrays` utility class
```java
import java.util.Arrays;

Arrays.toString(marks);              // "[78, 92, 65, 45, 88]"
Arrays.sort(marks);                  // ascending, changes the original
int[] copy = Arrays.copyOf(marks, 10);   // new array, extra slots are 0
Arrays.fill(marks, 0);               // set every element to 0
Arrays.equals(a, b);                 // compare contents
```
`System.out.println(marks)` prints something like `[I@1b6d3586` (a memory reference), not the values. Use `Arrays.toString(marks)`.

## Copying: the trap
```java
int[] a = {1, 2, 3};
int[] b = a;        // NOT a copy. Both names point to the SAME array.
b[0] = 99;
System.out.println(a[0]);   // 99
```
For a real copy use `Arrays.copyOf(a, a.length)` or `a.clone()`.

## 2D arrays (a table of rows and columns)
```java
int[][] table = {
    {1, 2, 3},
    {4, 5, 6}
};
System.out.println(table[1][2]);   // 6  (row 1, column 2)

for (int r = 0; r < table.length; r++) {
    for (int c = 0; c < table[r].length; c++) {
        System.out.print(table[r][c] + " ");
    }
    System.out.println();
}
```
It uses nested loops from Day 5. `table.length` is the number of rows, and `table[r].length` is the number of columns in row `r`.

## Practice problem: Class Marks Analyzer

**Scenario:** A teacher wants a console tool to analyse one subject's marks for a class.

**Task:** Write `MarksAnalyzer.java` that does the following.

1. Ask for the number of students `n` (must be at least 1, ask again if not).
2. Read the marks of each student into an `int[]` (each mark must be between 0 and 100, ask again if invalid).
3. Calculate and print:
   - Total and average marks
   - Highest marks and **which student** (position) got them
   - Lowest marks and which student got them
   - Number of students **above the average**
   - Number of students who **passed** (pass mark is 50) and who failed
4. Search: ask for a mark to look for, and print whether any student scored it and at which position (print the first match, or "Not found").
5. Print all marks in a table, one line per student, with a "Pass" / "Fail" label.

**Rules:**
- Use an array, not separate variables.
- Use a `for` loop for input and a for-each loop for at least one calculation.
- Use `printf` for the average (2 decimal places).
- Use `Arrays.toString()` once to print the full array.

**Sample input:**
```
Number of students: 5
Marks: 78 92 65 45 88
Search for: 65
```

**Expected output:**
```
Marks        : [78, 92, 65, 45, 88]
Total        : 368
Average      : 73.60
Highest      : 92 (Student 2)
Lowest       : 45 (Student 4)
Above average: 3
Passed       : 4
Failed       : 1
Search 65    : Found at Student 3

Student 1 : 78 - Pass
Student 2 : 92 - Pass
Student 3 : 65 - Pass
Student 4 : 45 - Fail
Student 5 : 88 - Pass
```

**Test it with these too:**
- One student only (average equals that mark, above average is 0).
- Everyone scores the same mark (above average is 0).
- Searching for a mark nobody got (should say "Not found").
- Entering 105 or -5 as a mark (should ask again).
- Entering 0 students (should ask again).

**Bonus:**
1. Use `Arrays.sort()` on a **copy** of the marks and print a rank list from highest to lowest: `92 88 78 65 45`.
2. Store marks of 3 subjects for each student in a 2D array and print each student's total.

## Common mistakes
- `ArrayIndexOutOfBoundsException`: using index `marks.length` (the last valid index is `length - 1`), or `<=` in the loop condition.
- Writing `marks.length()` instead of `marks.length`.
- Printing an array directly, which shows a memory reference.
- Thinking `b = a` makes a copy.
- Comparing arrays with `==`, which compares references, not contents. Use `Arrays.equals`.
- Starting the maximum at `0` instead of `marks[0]`.

## Quick check
1. What is the index of the last element of an array of size 8?
2. What does `new int[3]` contain?
3. What happens if you write `marks[5]` on an array of size 5?
4. Why does `int[] b = a;` not create a copy?
5. What is the difference between `arr.length` and `str.length()`?
