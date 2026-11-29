# Lab 05 - JUnit 5 shopping cart tests

Muhammad Ammar Usmani, SE241095

The table contains 14 case groups covering all six requirements. Parameterized rows expand the suite to 21 JUnit invocations. BeforeEach creates a fresh cart. The suite uses DisplayName, assertEquals, assertThrows, assertAll and CsvSource.

```powershell
mvn clean test
```

For the failure-and-fix exercise, the author-written implementation was first run with the controlled one-line boundary defect `percent >= 50`. The valid 50% case raised an unexpected IllegalArgumentException. The final source uses `percent > 50` and accepts 50%.

Working assumptions: item names are matched exactly; adding an existing name retains its original unit price; a later valid discount replaces the previous discount. Tests based on the six supplied requirements use the same price for repeated names. No instructor-supplied ShoppingCart source was included in the handout, so this is an implementation of the stated requirements and an explicitly controlled defect demonstration.

The final project contains the repaired class. The source of the temporary faulty version is retained as a text file so that it is excluded from compilation.
