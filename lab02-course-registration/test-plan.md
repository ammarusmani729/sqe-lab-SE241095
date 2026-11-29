# Test Plan: University Student Portal - Course Registration

Muhammad Ammar Usmani | SE241095 | 29 November 2026

## 1. Introduction
This plan describes testing for the Course Registration module. The source is SQE_Lab_02.pdf, page 11. The planning work is complete. The portal cases are designed, not executed, because no test portal was provided. A small Java checker reads the saved plan and workbook to verify the design files.

## 2. Objectives
- Check that an open course with a seat can be added.
- Check that full courses, duplicates and a seventh course are rejected.
- Check that a registered course can be dropped before the deadline.
- Link every requirement to at least one test case.

## 3. Scope
In scope: adding and dropping courses, seat availability, the six-course limit, duplicate checks, login precondition and deadline checks.

Out of scope: payment, grades, prerequisites, timetable clashes, load testing, concurrent seat booking and the login mechanism itself. The handout does not specify those rules.

## 4. Requirements to be Tested
| ID | Requirement |
|---|---|
| REQ-01 | A logged-in student can add a course that is open and has seats available. |
| REQ-02 | The system shall not allow adding a course that is full. |
| REQ-03 | The system shall not allow a student to register for more than 6 courses in a semester. |
| REQ-04 | The system shall not allow adding the same course twice. |
| REQ-05 | A student can drop a registered course before the drop deadline. |

## 5. Test Approach
Prepare repeatable manual cases using valid and invalid data. Start each case with its stated registration count, course state and login state; reset data between cases. Run TC-04 and TC-05 to check the sixth/seventh-course boundary. Run TC-07 to TC-09 around the drop deadline. Compare the message, registered course list, count and remaining seats with the expected result. Record actual results only after portal execution.

The workbook has 12 cases: 4 positive and 8 negative. All Actual Result cells are blank and Status is Not Run. Lab2DesignCheck.java verifies the saved plan sections and workbook counts; it does not execute portal tests.

Working assumptions: the sample student is S1001; course IDs and all dates are synthetic. The test deadline is 5 December 2026 at 17:00:00, Asia/Karachi local time. Before means strictly earlier, so equality is rejected. Closed courses cannot be added and unregistered courses cannot be dropped. Seats decrease by one after a successful add and increase by one after a successful drop. Exact messages are proposed test oracles, not supplied portal wording. Confirm these assumptions with the module owner before portal execution. Multiple simultaneous rule failures are outside these cases, so error-message precedence is not prescribed.

## 6. Test Environment
Design tools: Windows 11, a Markdown editor, an XLSX-compatible spreadsheet application, Git and GitHub. Portal execution needs a separate test portal, a supported browser, S1001 test account, editable course fixtures and a controllable test clock. Do not use a live student account. The optional design checker uses Java 17 and has no browser, database or real portal connection.

## 7. Roles
Muhammad Ammar Usmani (SE241095) is the test planner and tester for this individual lab. He prepares the plan, cases and RTM. The module owner would confirm requirement assumptions and provide the test environment before portal execution.

## 8. Schedule
Day 1: read requirements, record assumptions and write the plan.

Day 2: write the test cases, build the RTM and review coverage. These design deliverables are completed for this submission on 29 November 2026.

Day 3: run the portal cases after a test environment is supplied; this activity is planned.

Day 4: report portal defects, retest fixes and update results; this activity is planned.

The saved design files are checked with Java on 29 November 2026.

## 9. Entry and Exit Criteria
Design entry: the five course registration requirements and lab format are available.

Design exit: all 11 plan sections are present, at least 8 cases exist, at least 3 are negative, boundary checks are included, and the RTM shows every requirement covered. This submission meets those design criteria.

Portal execution entry: requirements and assumptions confirmed, test site ready, accounts and fixtures created, test clock available.

Portal execution exit: every planned case executed, every actual result recorded, no open High priority defect, and all five requirements still covered. These execution criteria have not yet been assessed.

## 10. Risks
The portal may be unavailable: keep cases Not Run until a test site is supplied. Ambiguous deadline rules or message wording: obtain confirmation before execution. Shared data or a real clock may make cases unreliable: reset fixtures for each case and use a controlled clock. Requirement changes: update the plan, cases and RTM together.

## 11. Deliverables
The deliverables are this test plan, lab02-course-registration.xlsx with TestCases and RTM sheets, the CSV copy, a defect-list file, rendered evidence views, the lab report and the GitHub link. The Java design checker confirms the saved workbook counts and plan sections. Portal defects will be recorded after portal execution; none are claimed in this planning submission.
