# Rust Fundamentals: Types, Strings, Collections, Structs, and Running Code

Rust is compiled. Cargo is the standard tool for creating, building, testing, and running Rust projects.

## 1. Variables and basic data types

Variables are immutable by default. Use `mut` when a value needs to change.

| Type | Example | Meaning |
|---|---|---|
| `i32` | `let age: i32 = 21;` | Signed 32-bit integer |
| `u32` | `let count: u32 = 3;` | Unsigned 32-bit integer |
| `f64` | `let price: f64 = 4.50;` | 64-bit decimal |
| `bool` | `let ready: bool = true;` | True or false |
| `char` | `let grade: char = 'A';` | Unicode scalar value |
| `String` | `String::from("Rust")` | Owned, growable text |

```rust
fn main() {
    let age: i32 = 21;
    let price: f64 = 4.50;
    let ready: bool = true;
    let grade: char = 'A';
    let language: String = String::from("Rust");

    println!("{age}, {price}, {ready}, {grade}, {language}");
}
```

## 2. Strings

Rust has string slices (`&str`) and owned strings (`String`).

```rust
fn main() {
    let borrowed: &str = "hello";
    let mut owned = String::from("Rust");
    owned.push_str(" language");

    println!("{borrowed}");
    println!("{owned}");
    println!("Length in bytes: {}", owned.len());
}
```

A string's byte length is not always the same as its character count because UTF-8 characters can use multiple bytes. Strings cannot be indexed by integer.

## 3. Arrays, vectors, and maps

Arrays have a fixed length; vectors can grow.

```rust
fn main() {
    let scores = [80, 90, 95];
    println!("{}", scores[0]);

    let mut languages = vec!["Rust", "Python"];
    languages.push("Java");
    println!("{:?}", languages);
}
```

A hash map stores key/value pairs:

```rust
use std::collections::HashMap;

fn main() {
    let mut student = HashMap::new();
    student.insert("name", "Alex");
    student.insert("grade", "A");
    println!("{:?}", student.get("name"));
}
```

## 4. Structs and enums

A struct groups related fields. An enum represents one of several variants.

```rust
struct Student {
    name: String,
    student_id: u32,
}

enum Status {
    Active,
    Inactive,
}

fn main() {
    let student = Student {
        name: String::from("Alex"),
        student_id: 1001,
    };
    let status = Status::Active;
    println!("{}: {}", student.name, student.student_id);

    match status {
        Status::Active => println!("Active"),
        Status::Inactive => println!("Inactive"),
    }
}
```

## 5. Conditionals and loops

```rust
fn main() {
    let score = 85;
    if score >= 70 {
        println!("Pass");
    } else {
        println!("Keep practicing");
    }

    for number in 0..3 {
        println!("{number}");
    }

    let mut count = 3;
    while count > 0 {
        println!("{count}");
        count -= 1;
    }
}
```

## 6. Functions

```rust
fn add(first: i32, second: i32) -> i32 {
    first + second
}

fn main() {
    println!("{}", add(4, 6));
}
```

The final expression is returned when it has no semicolon.

## 7. How to create, build, and run

1. Install Rust using [rustup](https://rustup.rs/).
2. Create a project:

```bash
cargo new hello_rust
cd hello_rust
```

3. Replace the code in `src/main.rs`.
4. Run:

```bash
cargo run
```

Other useful commands:

```bash
cargo check
cargo fmt
cargo clippy
cargo test
cargo build --release
```

## Practice

- Declare signed and unsigned integer variables.
- Create a string and append text to it.
- Store three scores in a vector and calculate their average.
- Define a `Book` struct.
- Write a function that returns the larger of two integers.
