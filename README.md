# CarePoint - Hospital Management System

A desktop-based Hospital Management System built using Java Swing, MySQL, JDBC, and Maven.

## Features

- Dashboard with hospital statistics
- Patient management
- Doctor management
- Appointment management
- Billing management
- Reports and CSV export
- MySQL database integration

## Technologies Used

- Java 17
- Java Swing
- MySQL
- JDBC
- Maven

## Prerequisites

- JDK 17 or later
- MySQL Server
- Apache Maven

## Database Configuration

The application uses the `hospital_db` database.

Set your database credentials in PowerShell:

```powershell
$env:HMS_DB_URL = "jdbc:mysql://localhost:3306/hospital_db?serverTimezone=UTC"
$env:HMS_DB_USER = "root"
$env:HMS_DB_PASSWORD = "YOUR_MYSQL_PASSWORD"
```

Replace `YOUR_MYSQL_PASSWORD` with your own MySQL password locally. Never upload your actual password.

## Build and Run

Build the application:

```bash
mvn clean package
```

Run the application:

```bash
java -jar target/hospital-management-aat-redesigned-1.0.0.jar
```

## Author

Rishitha

## Project Type

Java Mini Project - Hospital Management System