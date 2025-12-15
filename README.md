# Student Management System

This is a Java-based Student Management System that allows users to manage student records efficiently.  
The project is built using Java and uses a database to store student information.  

## **Project Overview**

The Student Management System provides basic functionalities such as:

- Add new student records  
- Update existing student details  
- Delete student records  
- View all students in the system  

It demonstrates the use of Java programming concepts, database connectivity, and basic CRUD operations.

## **Project Structure**

StudentManagementSystem/
│
├── pom.xml # Maven project file
├── src/ # Source code folder
│ ├── main/
│ │ └── java/ # Java source files
│ └── test/ # Test files (if any)
├── target/ # Compiled files (ignored in GitHub)
├── README.md # This file
└── .gitignore # Git ignore file

## **Technologies Used**

- Java 17 (recommended)  
- Maven (for project management)  
- MySQL (or any relational database)  
- JDBC for database connectivity  

## **Database Setup**

1. Create a database called `studentdb` (or any preferred name).  
2. Update your database credentials in the configuration file (e.g., `DBConfig.java` or `application.properties`):

##**properties**##
username="your username"
password="your password"
database_name=studentdb
Replace your password with your actual password when running locally.
For submission, dummy values can be used.

Ensure the database has a table students with necessary columns:
CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50),
    age INT,
    course VARCHAR(50)
);

##**How to Run the Project**##

Open the project in your preferred IDE (Eclipse, IntelliJ, or VS Code).

Make sure Java 17 is active and Maven is configured.

Build the project:
mvn clean install
Run the main class to start the application.

Interact with the system using the console (if it’s console-based) or the GUI (if implemented).

##**Features / Functionalities**##

Add Student: Enter student name, age, and course
Update Student: Modify existing student details using ID
Delete Student: Remove student record by ID
View All Students: Display all records in the database.

