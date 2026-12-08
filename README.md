# 🎓 Student Grade Calculator

A simple Java console-based application that calculates students' final marks, assigns grades, and determines their pass or fail status.

## 📌 Project Description

The Student Grade Calculator is a beginner-friendly Java application developed to practice fundamental programming concepts.

It calculates the final result using assignment and examination marks with different weight percentages.

## ✨ Features

- Enter student name.
- Input assignment marks.
- Input examination marks.
- Validate marks between 0 and 100.
- Calculate final marks automatically.
- Assign grades based on final marks.
- Determine PASS or FAIL status.
- Display a formatted student result summary.

## 🧮 Calculation Method

The final mark is calculated using:

**Assignment – 40%**

**Examination – 60%**

```java
finalMarks = (assignment * 0.4) + (exam * 0.6);
```

## 📊 Grading System

| Final Marks | Grade |
|---|---|
| 85 – 100 | A |
| 70 – 84.99 | B |
| 55 – 69.99 | C |
| 40 – 54.99 | D |
| Below 40 | F |

**Pass Mark:** 40

## 🛠️ Technologies Used

- Java
- Java Scanner Class
- Conditional Statements
- Arithmetic Operators
- Input Validation

## ▶️ How to Run

1. Clone or download this repository.
2. Open the project in NetBeans or another Java IDE.
3. Locate `StudentGradeCalculator.java`.
4. Run the program.
5. Enter the required student details and marks.

## 💻 Sample Output

```text
Welcome to Student Grade Calculator!

Enter Student Name: Alex
Enter Assignment Marks: 80
Enter Examination Marks: 75

Student Details
---------------------------
Name: Alex
Assignment Marks: 80.0
Examination Marks: 75.0
Final Marks: 77.00
Grade: B
Status: PASS
```

## 👩‍💻 Author

**Umeshi Padiwela**

GitHub: [@UmeshiPadiwela](https://github.com/UmeshiPadiwela)

---

*Developed as a Java programming practice project.*
