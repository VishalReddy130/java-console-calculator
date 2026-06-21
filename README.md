# Console Calculator (Java)

A simple command-line calculator supporting addition, subtraction, multiplication, division, and modulo, with input validation and error handling.

## Requirements

- JDK 8+

## Build & Run

```bash
cd src
javac Calculator.java
java Calculator
```

## Usage

Enter expressions in the format `<number> <operator> <number>`:

```
=== Console Calculator ===
Operations: + - * / %   |  type 'exit' to quit

Enter expression (e.g. 5 + 3): 5 + 3
Result: 8

Enter expression (e.g. 5 + 3): 10 / 0
Error: division by zero

Enter expression (e.g. 5 + 3): exit
Goodbye!
```

## Features

- Supports `+ - * / %`
- Handles division/modulo by zero gracefully
- Validates malformed input instead of crashing
- Loops until the user types `exit`
