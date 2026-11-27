# Rust

Learn modern systems programming with Rust, focusing on ownership, borrowing, reliability, and performance.

## Folders

- `Beginner/` — variables, types, control flow, functions, and structs.
- `Intermediate/` — ownership, borrowing, enums, pattern matching, and error handling.
- `Advanced/` — traits, lifetimes, concurrency, async programming, and performance.
- `Projects/` — complete Rust applications.

## Suggested exercises

### Beginner
- Hello, World!
- Temperature converter
- Guessing game
- Basic calculator
- CLI unit converter

### Intermediate
- File search utility
- CSV summarizer
- JSON configuration reader
- To-do CLI
- Word frequency counter

### Advanced
- Multithreaded log processor
- Local HTTP server
- File integrity checker using cryptographic hashes
- Educational key-value database
- System information CLI

## Create and run a project

```bash
cargo new hello-rust
cd hello-rust
cargo run
```

Run checks with:

```bash
cargo fmt --check
cargo clippy -- -D warnings
cargo test
```
