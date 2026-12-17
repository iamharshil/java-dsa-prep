# Important Concepts

## `public class Variable`

- Everything in Java must live inside a `class` (unlike JS or Python, where you can write code directly at the top of a file).
- `public` means it's visible to the outside world (other classes, the JVM, etc.).
- When a class is `public`, its name (`Variable`) must match the filename (`Variable.java`).

## `public static void main(String[] args)`

This is the **entry point**—the JVM looks for this exact method when running a file.

- `public`: The JVM needs permission to call it from outside the class.
- `static`: The JVM can call `main` directly (`load class → run main`) without creating an object first.
- `void`: `main` does not return anything.
- `main`: The hardcoded method name Java looks for to start execution.
- `String[] args`: An array of strings that holds command-line arguments (e.g., `java Variable foo bar` → `args[0]` is `"foo"`, `args[1]` is `"bar"`).

## Why Java needs `class` + `main`

- **JS & Python** are scripting languages that run top-to-bottom from line 1.
- **Java** is a strict, object-oriented language built for large applications, so every file uses a `class` structure with an explicit `main` entry point.
- Java 21+ supports a shorter script style (`void main()` without `public class`), but almost all DSA prep and interviews still use `public static void main(String[] args)`.

## `JVM`

- **JVM (Java Virtual Machine):** The program that runs compiled Java bytecode.
