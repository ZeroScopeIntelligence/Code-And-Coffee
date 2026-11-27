# Java Fundamentals: Types, Strings, Collections, Classes, and Running Code

Java source code is compiled into bytecode and run by the Java Virtual Machine (JVM).

## 1. Variables and primitive data types

| Type | Example | Meaning |
|---|---|---|
| `int` | `int age = 21;` | Whole number |
| `long` | `long population = 8000000L;` | Large whole number |
| `float` | `float rate = 2.5f;` | Single-precision decimal |
| `double` | `double price = 4.50;` | Double-precision decimal |
| `char` | `char grade = 'A';` | UTF-16 code unit |
| `boolean` | `boolean ready = true;` | True or false |

`String` is a reference type, not a primitive.

```java
public class Main {
    public static void main(String[] args) {
        int age = 21;
        double price = 4.50;
        char grade = 'A';
        boolean ready = true;
        String name = "Alex";

        System.out.println(age);
        System.out.println(price);
        System.out.println(grade);
        System.out.println(ready);
        System.out.println(name);
    }
}
```

## 2. Strings

Strings represent text and are immutable.

```java
String language = "Java";
System.out.println(language.length());
System.out.println(language.toUpperCase());
System.out.println(language.substring(0, 2));
System.out.println("Learning " + language);
```

Use `.equals()` to compare string contents, not `==`.

## 3. Arrays and collections

Arrays have a fixed length:

```java
int[] scores = {80, 90, 95};
System.out.println(scores[0]);
for (int score : scores) {
    System.out.println(score);
}
```

Collections can grow or shrink. For example, an `ArrayList`:

```java
import java.util.ArrayList;

ArrayList<String> languages = new ArrayList<>();
languages.add("Java");
languages.add("Python");
System.out.println(languages.get(0));
```

## 4. Classes and objects

A class defines fields and behavior. An object is an instance of a class.

```java
class Student {
    String name;
    int studentId;

    Student(String name, int studentId) {
        this.name = name;
        this.studentId = studentId;
    }

    void introduce() {
        System.out.println(name + " (" + studentId + ")");
    }
}

public class Main {
    public static void main(String[] args) {
        Student student = new Student("Alex", 1001);
        student.introduce();
    }
}
```

## 5. Conditionals and loops

```java
int score = 85;
if (score >= 70) {
    System.out.println("Pass");
} else {
    System.out.println("Keep practicing");
}

for (int i = 0; i < 3; i++) {
    System.out.println(i);
}

int count = 3;
while (count > 0) {
    System.out.println(count);
    count--;
}
```

## 6. Methods

```java
static int add(int first, int second) {
    return first + second;
}
```

Call it from a static method in the same class: `System.out.println(add(4, 6));`.

## 7. How to compile and run

1. Install a JDK (Java Development Kit).
2. Save the example in a file named `Main.java`.
3. Open a terminal in that folder.
4. Compile and run:

```bash
javac Main.java
java Main
```

Check the installation with `java --version` and `javac --version`.

## Practice

- Create variables for your name, age, and GPA.
- Compare two strings using `.equals()`.
- Find the average of an array of numbers.
- Create a `Book` class with a constructor and a method.
- Write a method that returns the larger of two integers.
