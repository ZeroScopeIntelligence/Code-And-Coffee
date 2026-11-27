# Password Policy Feedback (Sample Inputs)

## Goal
Create a C program that evaluates fictional sample strings against a simple password policy and explains which rules each sample meets. This is a learning exercise, not a password generator or a place to enter real passwords.

## Requirements
- Use a function that accepts a sample string and returns a score or set of rule results.
- Check minimum length, uppercase, lowercase, digit, and symbol.
- Display feedback for each sample in the program.
- Do not save or transmit any input.

## Build and run
```bash
gcc -Wall -Wextra -Wpedantic -std=c11 main.c -o policy-checker
./policy-checker
```

## Stretch goals
- Separate policy evaluation from display logic.
- Add unit tests for edge cases.
- Explain that length and uniqueness matter and that a password manager is useful.

**Safety note:** Keep the program limited to fictional test strings included in the source. Never ask users to type a real password.
