# Class M2 – Student Portal

A beginner-level Java Swing desktop application developed as my 3rd Semester Java final project, specifically for students belonging to Class M2, a designated class/section at my college.

This project was one of my early attempts at building a desktop application with Java and connecting it to a MySQL database. It focuses on basic student registration, login authentication, and displaying student information.

## Features

- **Student Registration:** Allows students to create an account by entering their personal and academic details.
- **Login Authentication:** Allows registered students to log in using their email and password.
- **Student Profile:** Displays the student's registered information after successful login.
- **Database Integration:** Stores and retrieves student information from a MySQL database.

## Technologies Used

- **Java** – Core programming language.
- **Java Swing** – Building the graphical user interface (GUI).
- **Java AWT** – Layout management and GUI components.
- **MySQL** – Storing student account information.
- **JDBC** – Connecting the Java application to the MySQL database.
- **IntelliJ IDEA** – Development environment.

## GUI Layout Managers

The application uses the following Java layout managers to organize its interface:

- `GridBagLayout`
- `BoxLayout`
- `FlowLayout`

## Project Structure

```text
Class_M2-StudentPortal/
│
├── src/
│   ├── Main.java
│   ├── DBConnection.java
│   ├── LoginPage.java
│   ├── SignUp.java
│   └── ProfilePage.java
│
└── .gitignore
```

## Database

The application uses a local MySQL database named `student_portal` and a table named `student_accounts`.

JDBC is used to establish the database connection and execute SQL queries for student registration and login authentication.

### Database Operations

- **Registration:** Inserts new student information into the database.
- **Login:** Checks the provided email and password against registered account records.
- **Profile:** Retrieves student information using the logged-in student's email.

## Learning Outcomes

Through this project, I gained practical experience with:

- Building desktop GUI applications using Java Swing.
- Working with different Java AWT layout managers.
- Connecting Java applications to MySQL using JDBC.
- Writing and executing SQL queries.
- Implementing basic user registration and login functionality.
- Understanding how application interfaces interact with databases.

## Note

This was an early learning project developed as part of my 3rd Semester coursework. It was a simple, hands-on project that helped me understand the fundamentals of Java desktop application development and database connectivity.

It is not intended to be a production-ready student management system, but rather a reflection of my early learning and practical experience with Java and MySQL.
