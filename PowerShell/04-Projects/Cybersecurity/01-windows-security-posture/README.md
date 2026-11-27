# Windows Security Posture Snapshot

## Goal
Create a read-only PowerShell report showing a few security-related settings available on the local Windows computer.

## Requirements
- Display computer name, date, and PowerShell version.
- Query Windows Defender status when the relevant cmdlet is available.
- Query Windows Firewall profile status when the relevant cmdlet is available.
- Handle unavailable commands or permissions gracefully.
- Present results clearly; do not change any settings.

## Run
Open PowerShell in this folder and run:
```powershell
.\main.ps1
```

## Stretch goals
- Export the report to a text or CSV file.
- Add a check for pending Windows updates using an approved administrative source.
- Add a clear note when a setting could not be queried.

**Safety:** This project is intentionally read-only. Do not disable protections or change firewall/Defender settings as part of the exercise.
