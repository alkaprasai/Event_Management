# EventBridge – Event Management System

## Overview
EventBridge is a web-based Event Management System developed using Java, JSP, Servlets, and MySQL. The system helps users manage and book events online in a simple and organized way.

The application allows customers to explore venues, book events, manage their profiles, and make payments. Administrators can manage venues, users, bookings, expenses, payments, and services through the admin dashboard.

---

# Features

## User Features
- User Registration and Login
- Secure Password Encryption using BCrypt
- Session Management
- View Available Venues
- Book Events Online
- Booking Status Tracking
- Profile Management
- Activity Management
- Contact and About Pages

## Admin Features
- Admin Login Dashboard
- Manage Users
- Manage Venues
- Manage Bookings
- Manage Expenses
- Manage Payments
- Manage Event Services
- Revenue and Expense Tracking
- CSV Download Support

---

# Technologies Used

| Technology | Purpose |
|---|---|
| Java | Backend Logic |
| JSP | Frontend Pages |
| Servlet | Request Handling |
| MySQL | Database |
| JDBC | Database Connectivity |
| HTML/CSS | UI Design |
| JSTL & EL | Dynamic JSP Rendering |
| Maven | Dependency Management |
| BCrypt | Password Hashing |

---

# MVC Architecture

The project follows the MVC (Model View Controller) architecture.

## Model
Handles database operations and business data.

Examples:
- UserModel
- BookingModel
- ExpenseModel

## View
Handles frontend pages using JSP.

Examples:
- Index.jsp
- Bookings.jsp
- Profile.jsp
- Payments.jsp

## Controller
Handles requests and responses using Servlets.

Examples:
- UserLoginServlet
- UserRegisterServlet
- AdminProfileUpdateServlet

---

# Project Structure

```text
src/main/java/com
│
├── controller
├── dao
├── model
├── service
├── util
│
src/main/webapp
│
├── WEB-INF/views
├── css
├── assets
```

---

# Main Modules

## Authentication Module
- User Login
- User Registration
- Logout
- Session Handling

## Venue Management
- Add Venue
- Edit Venue
- Delete Venue
- Venue Availability Check

## Booking Management
- Book Venue
- Confirm Booking
- Cancel Booking
- Prevent Date Collision

## Payment Management
- Payment Tracking
- Revenue Management
- Payment Confirmation

## Expense Management
- Add Expenses
- Edit Expenses
- Delete Expenses
- Expense Reports

---

# Database

Database Used: MySQL

Database File:

```text
event_mgm.sql
```

Import the SQL file into MySQL before running the project.

---

# Setup Instructions

## 1. Clone the Repository

```bash
git clone https://github.com/Ankit0921/event_management
```

## 2. Import Project
- Open IntelliJ IDEA or Eclipse
- Import as Maven Project

## 3. Configure Database
Update database credentials inside:

```text
DBConnection.java
```

Example:

```java
private static final String URL = "jdbc:mysql://localhost:3306/event_mgm";
private static final String USER = "root";
private static final String PASSWORD = "your_password";
```

## 4. Import Database
Import:

```text
event_mgm.sql
```

into MySQL.

## 5. Run Project
- Configure Apache Tomcat
- Run the project
- Open browser:

```text
http://localhost:8080/event_management
```

---

# Security Features

## Password Encryption
Passwords are encrypted using BCrypt hashing.

## Session Management
Sessions are used to maintain user login securely.

## Validation
Input validation is implemented to prevent invalid data entry.

---

# Objectives

- Develop a simple event booking system
- Reduce manual booking effort
- Store records digitally
- Provide secure authentication
- Improve booking management
- Follow MVC architecture
- Improve user experience

---

# Future Improvements

- Online Payment Gateway Integration
- Email Notifications
- Mobile Responsive Improvements
- Real-time Booking Updates
- Admin Analytics Dashboard

---

# Authors

- Ankit Pyakurel
- Alka Prasai
- Aashutosh Basnet
- Jayanta Subedi
- Dipti Subedi
- Prajita Simkhada

---

# Conclusion

EventBridge simplifies event booking and management through a digital platform. The system improves efficiency, reduces manual work, and provides better management of venues, bookings, payments, and users using Java-based web technologies.

