# Software Quality Engineering Labs 1-5

Muhammad Ammar Usmani | SE241095 | DHA Suffa University

All five assigned lab tasks are included. Each lab has a PDF report and unedited screenshots of real Windows terminal windows bearing the student's name and roll number. No Notepad or generated terminal imitation is used in these reports.

| Lab | Project | Report |
|---|---|---|
| 1 - Introduction and setup | Root Maven project and `average/` | [Lab 1 PDF](Lab1_Report_SE241095.pdf) |
| 2 - Test planning | [Course Registration plan and workbook](lab02-course-registration) | [Lab 2 PDF](lab02-course-registration/Lab2_Report_SE241095.pdf) |
| 3 - Black-box testing | [Marks Entry](lab03-blackbox) | [Lab 3 PDF](lab03-blackbox/Lab3_Report_SE241095.pdf) |
| 4 - White-box testing | [ResultChecker and coverage workbook](lab04-whitebox) | [Lab 4 PDF](lab04-whitebox/Lab4_Report_SE241095.pdf) |
| 5 - JUnit 5 | [Shopping cart project](lab05-unit-testing) | [Lab 5 PDF](lab05-unit-testing/Lab5_Report_SE241095.pdf) |

## Run with Java 17

```powershell
# Lab 1: 10 passing JUnit tests
mvn clean test

# Lab 2: verify saved design files, not a live portal
cd lab02-course-registration
java Lab2DesignCheck.java
cd ..

# Lab 3: enter an integer mark after this command
cd lab03-blackbox
java MarksEntryChecker.java
cd ..

# Lab 4: four independent paths
cd lab04-whitebox
java ResultChecker.java 80 74
java ResultChecker.java 80 75
java ResultChecker.java 50 75
java ResultChecker.java 49 75
cd ..

# Lab 5: 21 passing JUnit invocations
mvn -f lab05-unit-testing/pom.xml clean test
```

Lab 2 is planning only: 12 cases, four positive and eight negative, and 100% requirement design coverage. Its portal cases are Not Run. Lab 3 uses an author-written program because no instructor source was supplied; all nine designed cases passed. Lab 4 reports the handout's node/edge/basis-path coverage convention, with 100% for the four-case set. Lab 5 records a controlled one-line defect in the author-written cart, its failed run, and the corrected passing run.

The generated Maven target folders are excluded from Git. Each workbook retains its editable formulas. The draw.io CFG file is also editable.
