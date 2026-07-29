Java Log Analyzer

Purpose: Want to simulate a real life situation a SOC analyst may see in their job.

Used by SOC Analysts and anyone that wants to be safe

Allows you to be sure that there haven't been ay breaches.

Version 1 Analyze logs and detect possible brute force attempts
# LoginGuard

## Overview

LoginGuard is a Java-based security log analyzer designed to simulate a real-world task performed by a Security Operations Center (SOC) analyst.

The program analyzes authentication logs to identify suspicious login activity, including possible brute-force attacks and abnormal login patterns.

## Features

Version 1 includes:

- Successful login tracking
- Failed login tracking
- Brute-force attack detection
- Suspicious IP address detection
- Failed login timeline analysis
- User risk assessment based on failed attempts

## How It Works

LoginGuard reads authentication log files and extracts important security information:

- Usernames
- Login status
- Timestamps
- IP addresses

The program then analyzes this data and generates a security report highlighting potentially suspicious activity.

## Technologies Used

- Java
- File I/O
- HashMaps
- ArrayLists
- Log parsing

## Example Output

(Add screenshots here)


## Future Improvements

Possible future additions:

- Real-time log monitoring
- Configurable alert thresholds
- Export reports to JSON
- Integration with SIEM platforms
- Web-based security dashboard
- GUI

## Purpose

This project was created to build practical cybersecurity and programming skills by simulating a simplified SOC monitoring tool.
