# Offline Security Log Review

## Goal
Build a small command-line tool that reviews a supplied sample log and counts failed sign-in events. This is a defensive, offline exercise; it does not connect to systems or collect real credentials.

## Concepts
- Reading text files
- Searching for known event phrases
- Counting and summarizing results
- Handling missing files

## Requirements
1. Read `sample.log` from this project folder.
2. Count lines containing the phrase `authentication failure` (case-insensitive).
3. Count lines containing `authentication success`.
4. Print a short summary and the total number of lines reviewed.
5. Handle a missing log file with a clear message.

## Run
```bash
python main.py
```

## Practice safely
Use only the included fictional sample log or logs you are authorized to review. Do not upload logs containing personal or confidential information.

## Stretch goals
- Add a date filter.
- Group events by source label from the sample data.
- Export the summary to a text report.
