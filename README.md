# Student Course Registration System – Java

A simple console-based Java application for managing students, courses, registrations, and grades.

This project was created as part of an academic assessment to practice Java fundamentals and Object-Oriented Programming concepts.

---

## Project Description

The system allows the user to:

- Add students
- View students
- Search for a student by ID (using recursion)
- Add courses
- Register students to courses
- Assign grades
- Calculate the average grade
- Determine PASS / FAIL
- Generate a report file with student grades

All operations are done through a console menu.

---

## Features

- Method overloading (adding students)
- Recursive student search
- Custom exception handling
- Interface + polymorphism
- Enum for grade status
- File generation using FileWriter
- LocalDate for registration date
- Arrays used for data storage (no ArrayList)

---

## Technologies & Concepts

- Java
- Object-Oriented Programming
- Interfaces
- Recursion
- Enums
- Custom Exceptions
- File Handling
- while / switch / for loops
- Basic dependency injection using shared DataStore

---

## Project Structure
university/
├── model/        (Student, Course, Registration, etc.)
├── exception/    (Custom exceptions)
├── service/      (Business logic)
└── main/         (MainApp, InputUtil, MenuPrinter)
---
### Layers Description

###  Model Layer
Represents domain objects:
- Student
- Course
- Registration
- Person
- GradeStatus (Enum)
- Displayable (Interface)

###  Service Layer
Contains business logic:
- StudentService
- CourseService
- RegistrationService
- GradeService
- ReportService
- DataStore (shared in-memory storage)

###  Main Layer
Handles user interaction:
- MainApp (application flow)
- InputUtil (console input helper)
- MenuPrinter (menu display)

---

##  Design Decisions

- **Shared DataStore** is injected into all services to simulate common memory.
- **Recursion** is used for student searching to satisfy assessment requirements.
- **Interface + Polymorphism** are demonstrated via `Displayable`.
- **Services are separated** by responsibility (Student, Course, Grade, Registration, Report).
- Arrays are used instead of collections to align with academic constraints.

---
## How to Run

1. Open the project in IntelliJ IDEA
2. Go to:university/main/MainApp.java 
3. Click Run ▶
4. Follow the console menu

---

## Sample Flow

1. Add students
2. Add courses
3. Register student to course
4. Assign grades
5. Calculate average
6. Save report

---

## Report File

Choosing **Save Report** creates a file called:report.txt
in the project root.

Example:
Report Date: 2026-02-25
Sara : 85.0
Ahmed : 60.0
---

## Author

Shahd Hamdy  
Backend Developer (Node.js / Java)

---

## Notes

Arrays were used instead of collections to match assessment requirements.