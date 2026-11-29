# Software Quality Engineering Lab 1

Muhammad Ammar Usmani  
Roll number: SE241095  
DHA Suffa University

This project completes the nine tasks in the Lab 1 handout. It includes the corrected Average program, a Calculator with ten JUnit 5 tests, the report, saved run output and evidence images.

## Run the project

Use Java 17 and Maven. From this folder:

```powershell
mvn clean test
cd average
javac Average.java
java Average
```

The final Calculator suite has ten passing tests. The corrected Average prints 70.0.

## What is included

- `src/main/java/com/dsu/sqe/Calculator.java`: add, subtract, multiply and divide.
- `src/test/java/com/dsu/sqe/CalculatorTest.java`: ten automated tests.
- `average/Average.java`: corrected Average program.
- `experiments/`: exact original faulty source and deliberate test/multiply mutations, saved as text so they do not enter the final build.
- `logs/`: actual commands, timestamps, exit codes, Maven output and Surefire reports from every stage.
- `screenshots/`: clearly labeled output captures made from those saved execution records.
- `reports/`: the full lab report and five documented Calculator cases.

## Deliberate failures

Changing the expected add result from 5 to 6 produced one failing test. Restoring 5 made the suite pass.
Changing multiply from `a * b` to `a + b` produced three failing multiplication tests. Restoring multiplication and running `mvn clean test` made all ten tests pass.

The final source is repaired. No deliberately failing test is left enabled.
