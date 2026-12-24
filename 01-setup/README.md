# Day 1: Java Setup and First Program

## What is Java?
Java is a high-level, object-oriented, statically typed language. Java code compiles to **bytecode**, which runs on any machine that has a JVM. This is what "write once, run anywhere" means.

## JDK vs JRE vs JVM
| Term | Full form | What it does |
|---|---|---|
| JVM | Java Virtual Machine | Runs the bytecode |
| JRE | Java Runtime Environment | JVM + libraries needed to run programs |
| JDK | Java Development Kit | Tools to write and compile (`javac`) + what's needed to run |

To learn Java, install the **JDK**.

## Check the installation
```bash
java -version
javac -version
```

## Compile and run
```bash
javac Hello.java   # creates Hello.class (bytecode)
java Hello         # runs it (no .class extension)
```

## Understanding the program
```java
public class Hello {
    public static void main(String[] args) {
        System.out.println("Hello, Java!");
    }
}
```
- `public class Hello`: a public class name must match the file name.
- `public`: the JVM can call `main` from outside the class.
- `static`: it can be called without creating an object.
- `void`: it returns nothing.
- `String[] args`: command-line arguments.
- `System.out.println`: prints a line and moves to the next one.

## print vs println
- `System.out.println("A");` prints and moves to a new line.
- `System.out.print("A");` prints and stays on the same line.

## Escape sequences
| Sequence | Meaning |
|---|---|
| `\n` | New line |
| `\t` | Tab space |
| `\"` | Double quote inside a string |
| `\\` | Backslash |

## Comments
```java
// single line comment
/* multi-line
   comment */
```

## Practice problem: Digital Visiting Card

**Scenario:** You are attending a job fair and want to print a digital visiting card in the console.

**Task:** Write `VisitingCard.java` that prints:
- Your name
- Role (for example, Java Full Stack Learner)
- City and state
- Email
- GitHub link
- Three skills, each on its own line

**Rules:**
- Use both `print` and `println` at least once.
- Use `\t` for alignment and `\"` to print a quote (for example, your motto).
- Add a comment at the top explaining what the program does.
- Draw a border with `=` or `*` characters.

**Sample output:**
```
==============================
 Name   : <your name>
 Role   : Java Full Stack Learner
 City   : <city>, Andhra Pradesh
 Email  : <your email>
 GitHub : <your link>
 Skills :
	- Java
	- Python
	- MySQL
 Motto  : "Learn in public"
==============================
```

## Common mistakes
- File name and class name don't match (Java is case-sensitive).
- Missing semicolon.
- Writing `java Hello.class` instead of `java Hello`.
- Forgetting the closing quote in a string.

## Quick check
1. Which one compiles your code: JVM or JDK?
2. Why is `main` static?
3. What is the difference between `print` and `println`?
