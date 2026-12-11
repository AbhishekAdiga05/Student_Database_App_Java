# Student Database Application

A simple command-line Java application for enrolling students, tracking courses, and managing tuition payments.

## Features

- Enroll one or more students in a single run.
- Generate a student ID using the student's class level.
- Enroll students in courses at **$600 per course**.
- Prevent blank and duplicate course entries.
- Display each student's courses and outstanding balance.
- Accept partial tuition payments while preventing invalid or excessive payments.
- Search the enrolled students by ID.

## Class levels

| Option | Level |
| --- | --- |
| 1 | Matric |
| 2 | Intermediate |
| 3 | B.tech |
| 4 | M.tech |

## Requirements

- Java Development Kit (JDK) 17 or later

## Run from the command line

Open PowerShell in the repository folder, then compile and run:

```powershell
Set-Location .\Student_Database_Application
New-Item -ItemType Directory -Force out
javac -d out src\studentdatabaseapplication\Student.java src\studentdatabaseapplication\StudentDatabaseApp.java
java -cp out studentdatabaseapplication.StudentDatabaseApp
```

Follow the prompts to enter student details, add courses, pay tuition, and optionally search by student ID. Press `Q` when prompted for a course to finish course enrollment.

## Run in an IDE

Open the `Student_Database_Application` folder as a Java project in your IDE. Run `studentdatabaseapplication.StudentDatabaseApp` and follow the console prompts.
