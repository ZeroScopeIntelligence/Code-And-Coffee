# PowerShell Beginner Concepts

A quick reference to common PowerShell building blocks.

## Output

Use `Write-Output` to send information to the pipeline (which is normally displayed in the console):

```powershell
Write-Output "Hello World"
```

## Variables

Variable names begin with `$`:

```powershell
$name = "Alex"
$age = 20
$isLearning = $true
```

PowerShell can infer many data types. You can also declare a type explicitly, such as `[int]$count = 3`.

## Common data types

- `[string]` — text
- `[int]` — whole numbers
- `[double]` — numbers with decimals
- `[bool]` — `$true` or `$false`
- Arrays — ordered collections, for example `$colors = @("blue", "green")`
- Hashtables — key/value collections, for example `$person = @{ Name = "Alex"; City = "San Antonio" }`

## User input

```powershell
$name = Read-Host "What is your name?"
Write-Output "Hello, $name!"
```

## Conditionals

```powershell
$score = 85

if ($score -ge 70) {
    Write-Output "Passed"
} else {
    Write-Output "Keep practicing"
}
```

## Loops

```powershell
foreach ($color in @("blue", "green", "purple")) {
    Write-Output $color
}
```

## Functions

```powershell
function Say-Hello {
    param([string]$Name)
    Write-Output "Hello, $Name!"
}

Say-Hello -Name "Alex"
```

## Helpful commands

- `Get-Help` — read help for a command.
- `Get-Command` — discover available commands.
- `Get-Member` — inspect an object's properties and methods.
- `Get-Location` — show the current working directory.
- `Set-Location` — change directories.

## Practice

1. Create a variable for your favorite programming language and display it.
2. Ask the user for two numbers and display their sum.
3. Use an `if` statement to check whether a number is positive, negative, or zero.
4. Use a loop to display the numbers 1 through 5.
5. Write a function that accepts a name and displays a greeting.
