# Java

Explore object-oriented programming, application design, collections, APIs, and testing with Java.

## Folders

- `Beginner/` — variables, primitive types, conditionals, loops, and methods.
- `Intermediate/` — classes, interfaces, collections, exceptions, and file I/O.
- `Advanced/` — concurrency, design patterns, persistence, and APIs.
- `Projects/` — complete Java applications.

## Suggested exercises

### Beginner
- Calculator
- Grade average calculator
- Number guessing game
- Unit converter
- Menu-driven program

### Intermediate
- Library management system
- Student records application
- Inventory manager
- CSV data importer
- To-do list with file persistence

### Advanced
- REST API with validation
- Multithreaded task queue
- SQLite-backed application
- Desktop notes application
- URL status checker for user-supplied endpoints

## Compile and run

Make sure a Java Development Kit (JDK) is installed. Open a terminal or Command Prompt in the folder containing your source file.

### Windows (Command Prompt or PowerShell)

If your source file is named `hello.java` and its class is named `hello`, compile and run it with:

```powershell
javac hello.java
java hello
```

### macOS or Linux

Use the same Java commands from the directory containing the source file:

```bash
javac hello.java
java hello
```

**Important:** Java filenames and class names are case-sensitive. If the source declares `public class Hello`, save it as `Hello.java` and run:

```bash
javac Hello.java
java Hello
```

For larger projects, use Maven or Gradle and include tests.
