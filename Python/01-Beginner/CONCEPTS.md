# Python Fundamentals: Types, Strings, Collections, and Running Code

This guide introduces common Python building blocks with examples you can run.

## 1. Variables and basic data types

Python assigns a type based on the value.

| Type | Example | Meaning |
|---|---|---|
| `int` | `age = 21` | Whole number |
| `float` | `price = 4.50` | Decimal number |
| `str` | `name = "Alex"` | Text |
| `bool` | `is_ready = True` | True or false |
| `NoneType` | `result = None` | No value yet |

```python
age = 21
temperature = 22.5
name = "Alex"
is_learning = True
nothing_yet = None

print(type(age))
print(type(temperature))
print(type(name))
print(type(is_learning))
print(type(nothing_yet))
```

## 2. Strings

Strings store text. Indexing starts at zero.

```python
language = "Python"
print(language[0])       # P
print(language[-1])      # n
print(language[0:3])     # Pyt
print(language.lower())
print(language.upper())
print(f"I am learning {language}.")
```

Strings are immutable: methods return new strings rather than changing the original.

## 3. Collections: list, tuple, set, and dictionary

```python
# List: ordered and changeable
languages = ["Python", "C", "Java"]
languages.append("Rust")
print(languages[0])

# Tuple: ordered and not changeable
point = (10, 20)
print(point[1])

# Set: unique values
unique_ids = {1, 2, 2, 3}
print(unique_ids)  # duplicates are removed

# Dictionary: key/value pairs
student = {"name": "Alex", "grade": 90}
print(student["name"])
student["grade"] = 95
```

## 4. Structures and classes

Python commonly groups related data with dictionaries, dataclasses, or classes.

```python
from dataclasses import dataclass

@dataclass
class Student:
    name: str
    student_id: int

student = Student("Alex", 1001)
print(student.name)
print(student.student_id)
```

## 5. Conditionals and loops

```python
score = 85
if score >= 70:
    print("Pass")
else:
    print("Keep practicing")

for language in ["Python", "C", "Java", "Rust"]:
    print(language)

count = 3
while count > 0:
    print(count)
    count -= 1
```

## 6. Functions

```python
def add(first: int, second: int) -> int:
    return first + second

print(add(4, 6))
```

## 7. Input and output

```python
name = input("What is your name? ")
print(f"Welcome, {name}!")
```

## 8. How to run Python code

1. Install Python 3 from [python.org](https://www.python.org/downloads/).
2. Save the example as `main.py`.
3. Open a terminal in that folder.
4. Run:

```bash
python main.py
```

On some Linux systems, use `python3 main.py`. Check your installation with `python --version` or `python3 --version`.

## Practice

- Create variables for your name, age, and favorite language.
- Ask the user for two numbers and print their sum.
- Store three books in a list and print each one.
- Create a `Student` class and instantiate two students.
- Write a function that returns the largest of two numbers.
