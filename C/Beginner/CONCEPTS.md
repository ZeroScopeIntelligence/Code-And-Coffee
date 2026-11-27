# C Fundamentals: Types, Strings, Arrays, Structures, and Running Code

C is a compiled language. You write source code, compile it, then run the executable.

## 1. Variables and basic data types

| Type | Example | Meaning |
|---|---|---|
| `int` | `int age = 21;` | Integer |
| `float` | `float rate = 2.5f;` | Single-precision decimal |
| `double` | `double price = 4.50;` | Double-precision decimal |
| `char` | `char grade = 'A';` | One character |
| `_Bool` | `_Bool ready = 1;` | Boolean-like value (0 or 1) |

Use `sizeof(type)` to inspect a type's size on your platform. Exact sizes can vary; include `<stdbool.h>` to use `bool`, `true`, and `false` in C99 and later.

```c
#include <stdio.h>
#include <stdbool.h>

int main(void) {
    int age = 21;
    float rate = 2.5f;
    double price = 4.50;
    char grade = 'A';
    bool ready = true;

    printf("age: %d\\n", age);
    printf("rate: %.2f\\n", rate);
    printf("price: %.2f\\n", price);
    printf("grade: %c\\n", grade);
    printf("ready: %d\\n", ready);
    return 0;
}
```

## 2. Strings

C does not have a built-in string type. A string is an array of characters ending with the null character `'\\0'`.

```c
#include <stdio.h>
#include <string.h>

int main(void) {
    char language[] = "C";
    printf("%s has %zu character(s)\\n", language, strlen(language));
    return 0;
}
```

Use bounded input such as `fgets` for reading a line:

```c
char name[50];
printf("Name: ");
if (fgets(name, sizeof name, stdin) != NULL) {
    printf("Hello, %s", name);
}
```

## 3. Arrays

Arrays hold a fixed number of elements of the same type. Indexes start at zero.

```c
#include <stdio.h>

int main(void) {
    int scores[] = {80, 90, 95};
    size_t count = sizeof scores / sizeof scores[0];

    for (size_t i = 0; i < count; i++) {
        printf("%d\\n", scores[i]);
    }
    return 0;
}
```

## 4. Structures

A `struct` groups related fields, possibly of different types.

```c
#include <stdio.h>

struct Student {
    char name[40];
    int student_id;
    double grade;
};

int main(void) {
    struct Student student = {"Alex", 1001, 91.5};
    printf("%s: %d, %.1f\\n",
           student.name, student.student_id, student.grade);
    return 0;
}
```

## 5. Conditionals and loops

```c
int score = 85;
if (score >= 70) {
    puts("Pass");
} else {
    puts("Keep practicing");
}

for (int i = 0; i < 3; i++) {
    printf("%d\\n", i);
}

int count = 3;
while (count > 0) {
    printf("%d\\n", count);
    count--;
}
```

## 6. Functions

```c
int add(int first, int second) {
    return first + second;
}
```

Call it from `main`: `printf("%d\\n", add(4, 6));`.

## 7. How to compile and run

Install a C compiler such as GCC or Clang.

**Linux / macOS (GCC or Clang):**
```bash
gcc -std=c11 -Wall -Wextra -Wpedantic main.c -o main
./main
```

**Windows (MinGW-w64 GCC):**
```powershell
gcc -std=c11 -Wall -Wextra -Wpedantic main.c -o main.exe
.\\main.exe
```

## Practice

- Declare one variable of each basic type.
- Print the length of a string using `strlen`.
- Calculate the average of an integer array.
- Create a `struct Student` and print its fields.
- Write a function that returns the larger of two integers.
