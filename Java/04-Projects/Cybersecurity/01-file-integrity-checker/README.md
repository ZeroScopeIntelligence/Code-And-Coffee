# File Integrity Checker

## Goal
Build a Java command-line program that calculates a SHA-256 digest for a user-selected practice file and compares it with a previously recorded digest. This teaches integrity verification using a standard cryptographic hash.

## Requirements
1. Accept a path to a practice file.
2. Read its bytes and calculate SHA-256 using `MessageDigest`.
3. Display the digest in hexadecimal.
4. Add a comparison mode that checks a supplied expected digest.
5. Handle missing files and I/O errors.

## Compile and run
From this folder:
```bash
javac Main.java
java Main
```

## Stretch goals
- Store a baseline digest in a local text file.
- Add tests for modified and unchanged sample files.
- Explain why a hash detects changes but does not prove who created a file.

Use files you own or are authorized to inspect. Do not modify system files for this exercise.
