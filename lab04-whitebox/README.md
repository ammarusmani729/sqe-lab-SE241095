# Lab 04 - White-box testing

Muhammad Ammar Usmani, SE241095

ResultChecker.java contains the supplied getResult method plus a command-line main method. The CFG uses the lab's convention: statement coverage is measured by numbered nodes and branch coverage by CFG edges. It is a hand-derived graph coverage table, not a measured Java line-coverage tool report.

There are 8 nodes, 10 edges and 3 decision nodes. E - N + 2 = 4 and P + 1 = 4. Four mutually exclusive result assignments require four tests for full node, edge and independent-path coverage.

Run, for example:

```powershell
java ResultChecker.java 80 74
java ResultChecker.java 80 75
java ResultChecker.java 50 75
java ResultChecker.java 49 75
```

The editable diagram is cfg-result-checker.drawio. Test cases and formula-based matrices are in lab04-coverage-table.xlsx.
