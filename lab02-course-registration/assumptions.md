# Course Registration test assumptions

The five requirements come from SQE_Lab_02.pdf, page 11. The following details are proposed for repeatable test design and the test design:

- S1001, SE201, C1 through C6 and the test deadline are synthetic fixtures.
- The deadline is 5 December 2026 at 17:00:00, Asia/Karachi local time. "Before" is interpreted strictly: equality is rejected.
- The messages in the cases are proposed expected messages. The handout does not define their exact wording.
- Adding a course consumes one seat; dropping one releases one seat.
- A closed course cannot be added; a course not registered cannot be dropped.
- Each case starts from fresh state. The existing course count is for the current semester.
- These assumptions need confirmation before using the cases on a real portal.

The workbook records planning coverage only. Its blank Actual Result fields and Not Run statuses must be filled only after portal execution. Passing the Java design-file check does not establish real portal behavior.
