# 🎓 Student Management System (Java JDBC)

A console-based **Student Management System** built using **Java, JDBC, and MySQL** following the **DAO (Data Access Object) Pattern**. This project performs complete CRUD (Create, Read, Update, Delete) operations on a MySQL database.

## 🚀 Features

* ➕ Add a new student
* 📋 View all students
* 🔍 Search a student by ID
* ✏️ Update student information
* 🗑️ Delete a student by ID
* 💾 Persistent data storage using MySQL

## 🛠️ Technologies Used

* Java
* JDBC (Java Database Connectivity)
* MySQL
* MySQL Connector/J
* VS Code

## 📂 Project Structure

```text
StudentManagementSystem/
│
├── App.java
│
├── Student/
│   ├── Model/
│   │   └── Student.java
│   │
│   ├── DAO/
│   │   └── StudentDAO.java
│   │
│   └── database/
│       └── DBConnection.java
```

## 🗄️ Database

**Table:** `student`

| Column      | Type              |
| ----------- | ----------------- |
| id          | INT (Primary Key) |
| name        | VARCHAR           |
| email       | VARCHAR           |
| phoneNumber | VARCHAR           |
| rollNo      | INT               |
| section     | VARCHAR           |

## ▶️ How to Run

1. Clone the repository.
2. Open the project in VS Code.
3. Create a MySQL database and the `student` table.
4. Update the database URL, username, and password in `DBConnection.java`.
5. Add the MySQL Connector/J JAR to the project's libraries.
6. Run `App.java`.

## 📸 Sample Menu

```text
--- Student Management System ---

1. Add Student
2. View All Students
3. Search Student By ID
4. Delete Student
5. Update Student
6. Exit
```

## 📚 Concepts Practiced

* Object-Oriented Programming (OOP)
* Encapsulation
* Constructors & Getters
* JDBC Connectivity
* PreparedStatement
* ResultSet
* Exception Handling
* DAO Design Pattern
* CRUD Operations
* MySQL Database Integration

## 🎯 Future Improvements

* Search students by name
* Sort students by roll number
* Input validation
* Logging
* Spring Boot REST API version
* Web-based frontend

## 👨‍💻 Author

**Mahnoor Tariq** (`mt349`)

