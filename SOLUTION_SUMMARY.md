# BYT Task 3 - JUnit Testing Lab - Solution Summary

## Overview
This document summarizes the completed JUnit testing assignment, including all tutorial exercises and assignment tasks.

## Project Structure
```
src/
├── main/java/
│   ├── a_Introductory/     # Tutorial exercises
│   │   ├── Fibonacci.java
│   │   ├── Point.java
│   │   ├── Vector2D.java
│   │   ├── Line.java
│   │   └── Quadrilateral.java
│   └── b_Money/            # Assignment tasks
│       ├── Currency.java
│       ├── Money.java
│       ├── Account.java
│       ├── Bank.java
│       ├── AccountExistsException.java
│       └── AccountDoesNotExistException.java
└── test/java/
    ├── a_Introductory/
    │   ├── FibonacciTest.java
    │   ├── PointTest.java
    │   ├── Vector2DTest.java
    │   ├── LineTest.java
    │   └── QuadrilateralTest.java
    └── b_Money/
        ├── CurrencyTest.java
        ├── MoneyTest.java
        ├── AccountTest.java
        └── BankTest.java
```

## Part 1: Tutorial Exercises

### 1. Fibonacci (a_Introductory/Fibonacci.java)
**Bug Found:** Line 20
- **Issue:** Used `fib(n-2) + fib(n-3)` instead of `fib(n-1) + fib(n-2)`
- **Symptom:** StackOverflowError due to infinite recursion
- **Fix:** Changed to correct Fibonacci formula: `fib(n-1) + fib(n-2)`
- **How Found:** Test failed with StackOverflowError, indicating infinite recursion in base cases

### 2. Vector2D (a_Introductory/Vector2D.java)
**Bug Found:** Line 27
- **Issue:** Dot product used subtraction: `x * other.x - y * other.y`
- **Symptom:** Test expected 10.0 but got 2.0
- **Fix:** Changed to addition: `x * other.x + y * other.y`
- **How Found:** Unit test for dot product failed with wrong result (2.0 instead of 10.0)

### 3. Quadrilateral (a_Introductory/Quadrilateral.java)
**Bug Found:** Line 39
- **Issue:** First perpendicularity check used `>` instead of `<`
- **Symptom:** Rectangle and square detection failed
- **Fix:** Changed `Math.abs(v1.dotProduct(v2)) > epsilon` to `< epsilon`
- **How Found:** Tests for isRectangle() and isSquare() failed on valid rectangles/squares

## Part 2: Assignment Tasks

### Currency and Money Classes
**Implementation:** Both classes were fully implemented with all required methods.

#### Currency.java - Implemented Methods:
- `universalValue(Integer amount)` - Converts amount to universal currency
- `getName()` - Returns currency name
- `getRate()` - Returns exchange rate
- `setRate(Double rate)` - Updates exchange rate
- `formatAmount(Integer amount)` - Formats amount with decimals and currency name
- `equals(Currency other)` - Case-insensitive currency comparison

#### Money.java - Implemented Methods:
- `getAmount()` - Returns the amount
- `getCurrency()` - Returns the currency
- `toString()` - String representation using currency formatter
- `universalValue()` - Converts to universal currency value
- `equals(Money other)` - Compares based on universal value
- `add(Money other)` - Adds two Money objects with currency conversion
- `sub(Money other)` - Subtracts Money objects with currency conversion
- `isZero()` - Checks if amount is zero
- `negate()` - Returns negated Money
- `compareTo(Money other)` - Compares based on universal value

#### Test Coverage:
- **CurrencyTest.java:** 6 tests covering all Currency methods
- **MoneyTest.java:** 10 tests covering all Money methods including arithmetic operations

### Bank and Account Classes

#### Account.java
**Bug Found:** Lines 50-52 (transfer method)
- **Issue:** Transfer logic reversed - deposited to source, withdrew from target
- **Symptom:** After transferring 6000 from 10000, account had 16000 instead of 4000
- **Fix:** Changed order to: `this.withdraw(amount); target.deposit(amount);`
- **How Found:** AccountTest.testTransfer() showed incorrect balances after transfer

#### Bank.java
**Bug #1:** Lines 70-77 (getBalance method)
- **Issue:** Returned null instead of throwing AccountDoesNotExistException
- **Symptom:** Test expected exception but got null
- **Fix:** Added proper exception throwing when account is null
- **How Found:** BankTest.testGetBalanceNonExistentAccount expected exception but none was thrown

**Bug #2:** Lines 86-95 (transfer method)
- **Issue:** Only checked source account existence, not target account
- **Symptom:** NullPointerException when transferring to non-existent account
- **Fix:** Changed condition to: `if (from == null || to == null)`
- **How Found:** BankTest.testTransferToNonExistentAccount threw NullPointerException instead of AccountDoesNotExistException

#### Test Coverage:
- **AccountTest.java:** 5 tests covering deposits, withdrawals, transfers, and balance checks
- **BankTest.java:** 12 tests covering account management, transactions, and error conditions

## Test Results

### Final Test Run:
```
Tests run: 46, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

All tests pass successfully after fixing all identified bugs.

## Key Learning Points

1. **Unit Testing:** Comprehensive test coverage helps identify bugs early
2. **JUnit 4 Annotations:** Used `@Test`, `@Before`, and `@Test(expected=Exception.class)`
3. **Assertions:** Leveraged various JUnit assertions (assertEquals, assertTrue, assertFalse, etc.)
4. **Bug Detection:** Tests revealed logic errors, missing validations, and incorrect calculations
5. **Documentation:** Comments in code explain what each test validates and how bugs were found

## Testing Best Practices Demonstrated

1. **Test Isolation:** Each test is independent with setup in `@Before` methods
2. **Descriptive Names:** Test method names clearly describe what they test
3. **Assertion Messages:** Included descriptive messages in assertions
4. **Edge Cases:** Tested error conditions and exceptions
5. **Test Documentation:** Comments explain the purpose and expected behavior of each test

## How to Run Tests

```bash
# Compile and run all tests
mvn test

# Run a specific test class
mvn test -Dtest=FibonacciTest

# Run tests with verbose output
mvn test -X
```

## Dependencies

- Java 21
- JUnit 4.13.2
- Maven 3.x

