# Student Record Management System

A simple console-based Student Record Management System developed using Java, JDBC, and MySQL. This project performs basic CRUD operations (Create, Read, Update, Delete) for managing student records.

This project was created to practice Core Java concepts, JDBC connectivity, MySQL database operations, and layered project structure.

---

## Features

* Add Student
* View Student by ID
* View All Students
* Update Student Details
* Delete Student Record
* MySQL Database Connectivity using JDBC
* Console-based Menu Driven Application

---

## Technologies Used

* Java
* JDBC
* MySQL
* OOP Concepts

---

## Project Structure

```text
StudentRecordManagementSystem
│
├── src
│   └── com.management
│       ├── dao
│       ├── model
│       ├── service
│       └── ui
│
├── lib
│   └── mysql-connector-j.jar
│
├── bin
│
└── README.md
```

---

## Database Setup

Open MySQL Workbench or MySQL terminal and run:

```sql
CREATE DATABASE student_db;

USE student_db;

CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    age INT,
    grade VARCHAR(10)
);
```

---

## Configure Database

Open:

```text
DatabaseConnection.java
```

Update MySQL username and password:

```java
static String user = "root";
static String password = "your_password";
```

---

## Compile the Project

Open terminal inside project folder and run:

```bash
javac -cp "lib/*:src" -d bin src/com/management/ui/StudentManagementApp.java
```

---

## Run the Project

```bash
java -cp "bin:lib/*" com.management.ui.StudentManagementApp
```

---

## Sample Output

```text
1. Add Student
2. View Student by ID
3. View All Students
4. Update Student
5. Delete Student
6. Exit
```

---

## Concepts Used

* Classes and Objects
* Encapsulation
* Interfaces
* JDBC Connectivity
* CRUD Operations
* Layered Architecture

---

## Future Improvements

* Search Student by Name
* GUI Version using Java Swing
* Login Authentication
* Attendance Management

---

## Author

Ujjwal Kumar
3rd Year B.Tech AIML
Haldia Institute of Technology
