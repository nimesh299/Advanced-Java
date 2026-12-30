# Advanced Java Course Work

This repository contains two main parts of my Advanced Java coursework:

1. **Student Management System** – a small, standalone CRUD application.
2. **Lab Works** – individual practical programs completed during the Advanced Java course, including Java GUI, event handling, and database connectivity exercises.

---

## Project Structure

```text
Advanced-Java-main/
├── Student Management System/
│   ├── DBConnection.java
│   ├── Main.java
│   ├── StudentForm.java
│   └── StudentManagement.java
│
└── Lab Works/
    ├── Lab1/
    │   ├── FontStylesDemo.java
    │   ├── MyAddress.java
    │   ├── Question4.java
    │   ├── ShapesDemo.java
    │   └── ShowColor.java
    │
    ├── Lab2/
    │   ├── ChatForm1.java
    │   ├── GUIForm.java
    │   ├── InfoStore.java
    │   └── RGB.java
    │
    ├── Lab3/
    │   ├── KeyAdapterEx.java
    │   ├── KeyEventEx.java
    │   ├── MouseEventEg.java
    │   ├── OddEven.java
    │   └── WindowEventExample.java
    │
    └── Database connectivity lab works/
        ├── DBConnection.java
        ├── Lab4Console.java
        ├── Lab5Registration.java
        ├── Lab5StudentView.java
        ├── Lab6Scrollable.java
        ├── Lab7CallableStatement.java
        └── Lab7PreparedStatement.java
```

---

## 1. Student Management System

The **Student Management System** is a simple Java Swing application connected to a MySQL database. It demonstrates basic student record management using CRUD operations.

### Main features

- Add/register a student.
- Display student records in the application.
- Update an existing student record.
- Delete a student record.
- Search student records.
- Validate required form fields and student ID input.
- Prevent duplicate student IDs through the database constraint/error handling.

### Student information

The application works with these student fields:

- Student ID
- Name
- Gender
- Address
- Contact
- Email
- Faculty
- Semester

### Main source files

| File | Purpose |
|---|---|
| `Main.java` | Application entry point. |
| `StudentForm.java` | Swing form and user interface for managing student records. |
| `StudentManagement.java` | Database operations for adding, listing, updating, deleting, and searching students. |
| `DBConnection.java` | Creates the connection to the MySQL database. |

### Database configuration

The connection settings are in `Student Management System/DBConnection.java`.

The current configuration in the source code is:

```java
jdbc:mysql://localhost:3306/student_management
```

Username: `root`  
Password: empty (`""`)

Create the database and a `students` table whose columns match the fields used by `StudentManagement.java`:

```sql
CREATE DATABASE student_management;
USE student_management;

CREATE TABLE students (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    gender VARCHAR(20),
    address VARCHAR(255),
    contact VARCHAR(30),
    email VARCHAR(100),
    faculty VARCHAR(100),
    semester VARCHAR(30)
);
```

If your local MySQL username, password, database name, or port is different, update `DBConnection.java` accordingly.

---

## 2. Lab Works

The **Lab Works** folder contains separate Java programs organized by lab number. These are individual exercises; they are not one combined application.

### Lab 1 – Basic Java GUI and display exercises

| File | Exercise |
|---|---|
| `FontStylesDemo.java` | Demonstrates different font styles. |
| `MyAddress.java` | Displays address information. |
| `Question4.java` | Demonstrates displaying images. |
| `ShapesDemo.java` | Draws basic shapes. |
| `ShowColor.java` | Demonstrates colours in a GUI. |

### Lab 2 – Forms and GUI components

| File | Exercise |
|---|---|
| `ChatForm1.java` | Chat-style form interface exercise. |
| `GUIForm.java` | Java GUI form exercise. |
| `InfoStore.java` | Stores student information using Java objects and an `ArrayList`. |
| `RGB.java` | Demonstrates RGB colour values. |

### Lab 3 – Event handling

| File | Exercise |
|---|---|
| `KeyAdapterEx.java` | Demonstrates keyboard events using `KeyAdapter`. |
| `KeyEventEx.java` | Demonstrates key events. |
| `MouseEventEg.java` | Demonstrates mouse events. |
| `OddEven.java` | Uses keyboard events in an odd/even number exercise. |
| `WindowEventExample.java` | Demonstrates window events. |

### Database Connectivity Lab Works – JDBC

These exercises use JDBC to connect Java programs to MySQL.

| File | Exercise |
|---|---|
| `DBConnection.java` | Provides the shared database connection method for this lab folder. |
| `Lab4Console.java` | Console-based student record operations: insert, display, update, and delete. |
| `Lab5Registration.java` | Student registration form using Swing and database connectivity. |
| `Lab5StudentView.java` | Student record viewing interface. |
| `Lab6Scrollable.java` | Demonstrates scrollable database result-set handling. |
| `Lab7CallableStatement.java` | Demonstrates JDBC `CallableStatement`. |
| `Lab7PreparedStatement.java` | Demonstrates JDBC `PreparedStatement`. |

### Database configuration for JDBC lab works

The database connection settings are in `Lab Works/Database connectivity lab works/DBConnection.java`.

The current configuration is:

```java
jdbc:mysql://localhost:3306/advanced_java_lab
```

Username: `root`  
Password: empty (`""`)

Create the database before running the JDBC exercises:

```sql
CREATE DATABASE advanced_java_lab;
USE advanced_java_lab;
```

The JDBC programs expect a `students` table. The exact columns required can vary between the lab exercises. For example, `Lab4Console.java` uses `id`, `name`, `address`, `contact`, `faculty`, `level_name`, and `email`. Other exercises may use additional columns, so check the SQL statements in the relevant Java file and create a table that matches that exercise.

---

## Requirements

- Java Development Kit (JDK) compatible with the source code.
- MySQL Server for the database-connected applications.
- MySQL Connector/J added to the project's classpath for JDBC programs.
- An IDE such as Apache NetBeans, IntelliJ IDEA, or Eclipse (recommended for running and managing the projects).

The Lab 1–3 programs are standalone Java exercises unless their individual source code indicates otherwise. The Student Management System and Database Connectivity Lab Works require a working MySQL connection.

---

## How to Run

### Using NetBeans

1. Extract the repository.
2. Open NetBeans and create/open a Java project.
3. Add the relevant `.java` files to the project while preserving their package names.
4. For database-connected programs, add the MySQL Connector/J library to the project.
5. Start MySQL and create/configure the required database and table.
6. Check the relevant `DBConnection.java` settings.
7. Run the class containing `public static void main(String[] args)` for the exercise you want to execute.

### Important notes

- The two `DBConnection.java` files belong to different packages and use different database names. They are separate configurations; do not replace one with the other.
- Run each lab exercise independently. Not every Java file is intended to be launched as a single application.
- Database table structures must match the SQL statements in the program being run.
- This repository is a collection of coursework exercises and a basic student management project, rather than a single unified application.

---

## Technologies Used

- Java
- Java Swing / AWT
- JDBC
- MySQL
- `PreparedStatement`, `ResultSet`, and `CallableStatement`
- Java event handling (`KeyListener`, `KeyAdapter`, mouse and window events)
- Java collections (`ArrayList`)

---

## Purpose

This repository documents practical work completed as part of an Advanced Java course. It includes GUI programming, event handling, database connectivity, and a basic CRUD-based Student Management System.
