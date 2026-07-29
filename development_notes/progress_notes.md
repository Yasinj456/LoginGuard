# Development Notes

## July 10, 2026
Begining the LoginGuard project

Goals:
-Finish a solid Version 1 before August
-Have a good amount of security features in it
-Learn and enjoy the process

Work was a little inconsistent at the beginning, but I became more consistent as the project grew and more features were added.

## July 20, 2026

Continuing building LoginGuard.

Implemented:
- Reading and parsing authentication logs
- Tracking successful and failed login attempts
- Extracting usernames from log entries
- Using HashMaps to count failed attempts

Notes:
- Learned that HashMaps need to be created outside the while loop so the data is not reset while reading each log line.
- Fixed issues with output printing multiple times because of incorrect code placement.
- Added checks to skip empty or invalid log entries.

---

## July 27, 2026

Added more security analysis features.

Implemented:
- Tracking failed login timestamps using ArrayLists
- Brute-force detection for users with repeated failed attempts
- Suspicious IP address detection
- Failed login timeline output
- User risk assessment

Notes:
- Had to figure out how to store multiple timestamps for each user, which led to using a HashMap with ArrayLists.
- Improved the output to make it look more like a security report instead of just displaying raw counts.

---

## July 29, 2026

Focused on cleaning up and finishing Version 1.

Implemented:
- Split the main method into separate methods to improve organization
- Improved output formatting
- Added README documentation
- Added screenshots and organized the GitHub repository

Notes:
- Refactoring made the code easier to read and maintain.
- Finished Version 1 with the main security analysis features I wanted to include.

