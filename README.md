# Smart Employee Record Management System

## Project Overview

The **Smart Employee Record Management System** is a desktop-based application developed using Java Swing and PostgreSQL. It helps an administrator manage employee information through a graphical user interface.

The application provides employee record management, login authentication, dashboard statistics, and graphical representations of employee data.

## Features

- **User Login and Registration:** Secure authentication with password hashing.
- **Employee Management:** Add, view, update, and delete employee records.
- **Search Employees:** Search employee records by relevant details.
- **Department Filter:** Filter employees by department.
- **Dashboard Statistics:** View total employees, average salary, highest salary, and department-wise information.
- **Data Visualization:** Display employee information through charts.
- **Logout:** Securely exit the administrator session.
- **PostgreSQL Database:** Store employee and user information persistently.

## Technologies Used

- Java 21
- Java Swing
- JDBC
- PostgreSQL
- SQL
- Git and GitHub

## Project Structure

```text
SmartEmployeeRecordManagementSystem/
│
├── database/
│   └── schema.sql
│
├── lib/
│   └── postgresql-42.7.14.jar
│
├── src/
│   └── com/
│       └── employee/
│           ├── ChartPanel.java
│           ├── DatabaseConnection.java
│           ├── Employee.java
│           ├── EmployeeDAO.java
│           ├── EmployeeManagementFrame.java
│           ├── LoginFrame.java
│           ├── Main.java
│           ├── User.java
│           ├── UserDAO.java
│           ├── TestDashboardStats.java
│           └── TestEmployeeDAO.java
│
└── .gitignore
```

## Database Setup

1. Install PostgreSQL and open pgAdmin.
2. Create a database named `employee_management`.
3. Open the Query Tool for that database.
4. Execute the SQL commands from `database/schema.sql`.
5. Make sure PostgreSQL is running.

## How to Run the Project

### 1. Set the database password

Open PowerShell in the project folder and execute:

```powershell
$env:DB_PASSWORD="your_postgresql_password"
```

Replace the placeholder with your own PostgreSQL password.

### 2. Compile the Java files

```powershell
javac -cp "lib\postgresql-42.7.14.jar" -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
```

### 3. Run the application

```powershell
java -cp "out;lib\postgresql-42.7.14.jar" com.employee.LoginFrame
```

## Learning Outcomes

Through this project, I gained practical experience in:

- Java object-oriented programming.
- Building desktop applications using Java Swing.
- Connecting Java applications with PostgreSQL using JDBC.
- Performing database CRUD operations.
- Implementing login authentication and password hashing.
- Creating dashboard statistics and charts.
- Using Git and GitHub for version control.

## Application Screenshots

### 1. Login and Registration
![Login and Registration](screenshots/login-screen.png)

### 2. Employee Dashboard
![Employee Dashboard](screenshots/dashboard.png)

### 3. Employee Management
![Employee Management](screenshots/dashboard-details.png)

## Author

**Kumkum Dubey**

GitHub: [kumkumdubey7722-byte](https://github.com/kumkumdubey7722-byte)
