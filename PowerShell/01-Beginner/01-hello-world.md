# Lesson 01: Hello World

## Goal

Write and run your first PowerShell script.

## Your example

```powershell
Write-Output "Hello World"
```

## Understanding the code

- `Write-Output` sends an object to the PowerShell pipeline. For this example, the text appears in your console.
- `"Hello World"` is a string, which means text.
- The quotation marks tell PowerShell that the content is text.

PowerShell also supports the shorter command `echo "Hello World"`, but this lesson uses `Write-Output` to make the command's purpose clear.

## Create the script

1. Open a text editor, such as Visual Studio Code or Notepad.
2. Create a new file.
3. Enter the example code.
4. Save the file as `hello.ps1`.

## Run the script

Open PowerShell, navigate to the folder where you saved the file, and run:

```powershell
.\hello.ps1
```

If PowerShell reports that scripts are blocked by your system's execution policy, follow the guidance from your device administrator. Do not change execution-policy settings to run scripts you do not trust.

## Expected output

```text
Hello World
```

## Try it yourself

Change the message and display two lines:

```powershell
Write-Output "Welcome to Code & Coffee!"
Write-Output "I am learning PowerShell."
```

## What you learned

- How to use `Write-Output`.
- What a string is.
- How to save a file with the `.ps1` extension.
- How to run a PowerShell script.

## Next lesson

**Variables and Data Types** — learn how to store information in PowerShell variables.
