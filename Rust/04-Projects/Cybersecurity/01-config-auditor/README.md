# Sample Security Configuration Auditor

## Goal
Create a Rust program that reviews a small, fictional configuration file and flags settings that do not meet a simple security baseline. The program works only with a local sample file.

## Requirements
1. Read `sample.conf`.
2. Parse each non-empty line as a key/value pair separated by `=`.
3. Flag `remote_login=true` and `debug_mode=true`.
4. Report missing or malformed entries without crashing.
5. Print a summary of findings.

## Run
```bash
cargo run
```

## Stretch goals
- Accept a configuration path as a command-line argument.
- Add unit tests for safe, unsafe, and malformed values.
- Support comments beginning with `#`.

This is a toy baseline for learning. Real systems require organization-specific configuration standards and review.
