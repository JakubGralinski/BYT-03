# BYT Task 3 - JUnit Testing Lab

This project contains a complete implementation of the JUnit Testing Lab assignment for BYT (Black Box Testing) course.

## Project Description

This assignment demonstrates unit testing skills using JUnit 4 framework. It consists of two main parts:
1. **Tutorial Exercises** - Finding and fixing bugs in geometry-related classes
2. **Assignment Tasks** - Implementing and testing a banking system with Currency, Money, Bank, and Account classes

## Prerequisites

- Java 21 or higher
- Maven 3.x
- JUnit 4.13.2 (included as Maven dependency)

## Project Structure

```
├── src/
│   ├── main/java/
│   │   ├── a_Introductory/    # Tutorial exercises (Fibonacci, geometry classes)
│   │   └── b_Money/           # Banking system (Currency, Money, Bank, Account)
│   └── test/java/
│       ├── a_Introductory/    # Tests for tutorial exercises
│       └── b_Money/           # Tests for banking system
├── pom.xml                     # Maven configuration
├── README.md                   # This file
└── SOLUTION_SUMMARY.md         # Detailed solution documentation
```

## How to Build and Test

### Compile the project
```bash
mvn clean compile
```

### Run all tests
```bash
mvn test
```

### Run specific test class
```bash
mvn test -Dtest=CurrencyTest
mvn test -Dtest=FibonacciTest
```

### View test results
Test reports are generated in: `target/surefire-reports/`

## Test Results

✅ **All 46 tests passing:**
- a_Introductory package: 13 tests
- b_Money package: 33 tests

## Key Features

### Tutorial Exercises (a_Introductory)
- **Fibonacci:** Recursive Fibonacci number generation
- **Vector2D:** 2D vector operations including dot product
- **Point:** Point representation in 2D space
- **Line:** Line segment with length calculation
- **Quadrilateral:** Rectangle and square detection using vector mathematics

### Banking System (b_Money)
- **Currency:** Multi-currency support with exchange rates
- **Money:** Amount representation with currency conversion
- **Account:** Bank account with deposits, withdrawals, and transfers
- **Bank:** Account management and inter-account transfers
- **Exception Handling:** Custom exceptions for error scenarios

## Bugs Found and Fixed

### Tutorial Exercises
1. **Fibonacci:** Incorrect recursive formula causing stack overflow
2. **Vector2D:** Wrong dot product calculation (subtraction instead of addition)
3. **Quadrilateral:** Incorrect perpendicularity check for rectangle detection

### Banking System
1. **Account.transfer():** Reversed transfer logic (adding to source, removing from target)
2. **Bank.getBalance():** Returned null instead of throwing exception for non-existent accounts
3. **Bank.transfer():** Missing validation for target account existence

## Testing Methodology

### JUnit 4 Features Used
- `@Test` - Mark test methods
- `@Before` - Setup method run before each test
- `@Test(expected=Exception.class)` - Expected exception testing
- Various assertions: `assertEquals()`, `assertTrue()`, `assertFalse()`, `assertNull()`, `assertNotNull()`

### Test Coverage
- **Positive tests:** Verify correct behavior
- **Negative tests:** Verify error handling
- **Edge cases:** Zero amounts, currency conversions, etc.
- **Exception tests:** Verify proper exception throwing

## Documentation

For detailed information about:
- Bug descriptions and fixes
- Test case explanations
- Implementation details
- Learning outcomes

See: [SOLUTION_SUMMARY.md](SOLUTION_SUMMARY.md)

## Author

This solution was created as part of the BYT course assignment at PJATK (Polish-Japanese Academy of Information Technology).

## License

This is an educational project for academic purposes.

