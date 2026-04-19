# 🎓 Smart Attendance Management System

<div align="center">

![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.4-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Bootstrap](https://img.shields.io/badge/Bootstrap-5.3-7952B3?style=for-the-badge&logo=bootstrap&logoColor=white)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-3.x-005F0F?style=for-the-badge&logo=thymeleaf&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.x-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)

**A modern, secure, full-stack web application to manage student attendance digitally.**  
Built with Java Spring Boot · MySQL · Thymeleaf · Bootstrap 5 · Spring Security

</div>

---

## 📖 Table of Contents

- [Overview](#-overview)
- [Features](#-features)
- [Tech Stack](#-tech-stack)
- [Project Structure](#-project-structure)
- [Database Schema](#-database-schema)
- [Getting Started](#-getting-started)
  - [Prerequisites](#prerequisites)
  - [Setup & Run (Eclipse)](#setup--run-eclipse)
  - [Setup & Run (Terminal)](#setup--run-terminal)
- [Default Login Credentials](#-default-login-credentials)
- [Adding a New Admin](#-adding-a-new-admin)
- [Application Pages](#-application-pages)
- [Security & GitHub Safety](#-security--github-safety)
- [Team](#-team)
- [License](#-license)

---

## 🌟 Overview

The **Smart Attendance Management System** is a full-stack web application that replaces traditional paper-based attendance registers with a secure, fast, and beautiful digital system.

Teachers and administrators can:
- Log in securely with BCrypt-encrypted credentials
- Manage students (add, edit, delete, search)
- Mark daily attendance (Present / Absent) with auto date stamping
- View live analytics on the dashboard
- Filter attendance records by date or student

The application follows a strict **MVC (Model-View-Controller)** architecture and uses **Spring Security** to protect all routes from unauthorized access.

---

## ✅ Features

| Feature | Description |
|---|---|
| 🔐 **Secure Login** | Spring Security authentication with BCrypt password hashing |
| 👥 **Student Management** | Full CRUD — Add, Edit, Delete, Search students |
| 📅 **Attendance Tracking** | Mark Present/Absent per student per day with auto date |
| 📊 **Live Dashboard** | Real-time stats: Total Students, Present Today, Absent Today |
| 🔒 **Duplicate Prevention** | Unique constraint stops marking the same student twice in one day |
| 📱 **Mobile Responsive** | Works on desktop, tablet, and phone with Bootstrap 5 grid |
| 🎨 **Premium Dark UI** | Glassmorphism dark theme with smooth animations |
| 🔎 **Filter & Search** | Filter attendance by date or student; search students by name |
| 👤 **Admin Auto-Setup** | Default admin account is auto-created on first startup |

---

## 🛠 Tech Stack

### Backend
- **Java 17** — Programming language
- **Spring Boot 3.2.4** — Web framework (MVC, auto-configuration)
- **Spring Security** — Authentication & route protection
- **Spring Data JPA / Hibernate** — ORM (Object-Relational Mapping)
- **Maven** — Dependency management (`pom.xml`)

### Frontend
- **Thymeleaf** — Java server-side HTML template engine
- **Bootstrap 5.3** — Responsive CSS framework
- **Bootstrap Icons** — Icon library
- **Custom CSS** — Glassmorphism dark theme (`style.css`)

### Database
- **MySQL 8** — Relational database
- **JDBC** — Database connectivity

---

## 📁 Project Structure

```
smart_attendance_system/
│
├── src/main/java/com/attendance/app/
│   │
│   ├── config/
│   │   ├── SecurityConfig.java       # Spring Security setup & BCrypt bean
│   │   └── DataLoader.java           # Auto-creates default admin on startup
│   │
│   ├── controller/
│   │   ├── AuthController.java       # Handles /login and /forgot-password
│   │   ├── DashboardController.java  # Handles /dashboard with live stats
│   │   ├── StudentController.java    # Handles /students (CRUD operations)
│   │   └── AttendanceController.java # Handles /attendance (mark & view)
│   │
│   ├── service/
│   │   ├── UserService.java          # User account business logic
│   │   ├── StudentService.java       # Student management business logic
│   │   └── AttendanceService.java    # Attendance marking & queries
│   │
│   ├── repository/
│   │   ├── UserRepository.java       # JPA interface for users table
│   │   ├── StudentRepository.java    # JPA interface for students table
│   │   └── AttendanceRepository.java # JPA interface for attendance table
│   │
│   ├── model/
│   │   ├── User.java                 # Entity: maps to users table
│   │   ├── Student.java              # Entity: maps to students table
│   │   └── Attendance.java           # Entity: maps to attendance table
│   │
│   └── SmartAttendanceSystemApplication.java  # Main entry point
│
├── src/main/resources/
│   ├── templates/
│   │   ├── login.html                # Admin login page
│   │   ├── dashboard.html            # Analytics dashboard
│   │   ├── students.html             # Student list & search
│   │   ├── add-student.html          # Add new student form
│   │   ├── edit-student.html         # Edit existing student form
│   │   ├── attendance.html           # Mark & view attendance
│   │   ├── forgot-password.html      # Password reset request
│   │   └── reset-password.html       # Password reset form
│   │
│   ├── static/css/
│   │   └── style.css                 # Custom glassmorphism dark CSS
│   │
│   ├── application.properties        # ⚠️ GITIGNORED — your local credentials (never committed)
   └── application.properties.example # ✅ Safe template — copy this and fill in your values
│
└── pom.xml                            # Maven dependencies
```

---

## 🗄 Database Schema

The application uses **MySQL** with a database named `attendance_db`.  
Tables are **auto-created by Hibernate** on first startup — no manual SQL needed!

### `users` table
| Column | Type | Description |
|--------|------|-------------|
| `id` | INT PK AUTO | Auto-assigned unique ID |
| `email` | VARCHAR(255) UNIQUE | Admin login email |
| `password` | VARCHAR(255) | BCrypt-encrypted password |
| `role` | VARCHAR(50) | e.g. `ROLE_ADMIN` |

### `students` table
| Column | Type | Description |
|--------|------|-------------|
| `id` | INT PK AUTO | Auto-assigned unique ID |
| `name` | VARCHAR(100) | Student full name |
| `email` | VARCHAR(255) UNIQUE | Student email address |

### `attendance` table
| Column | Type | Description |
|--------|------|-------------|
| `id` | INT PK AUTO | Auto-assigned unique ID |
| `student_id` | INT FK | Foreign Key → `students.id` |
| `attendance_date` | DATE | Date of attendance record |
| `status` | VARCHAR(20) | `Present` or `Absent` |

### Entity Relationship

```
students ─────────────────── attendance
   id (PK)          ←──FK──  student_id
   name                       attendance_date
   email                      status
```

> **Unique Constraint:** `(student_id, attendance_date)` — prevents marking the same student twice in one day.

---

## 🚀 Getting Started

### Prerequisites

Make sure the following are installed on your machine:

- ✅ **Java 17+** — [Download](https://www.oracle.com/java/technologies/downloads/)
- ✅ **MySQL 8+** — [Download](https://dev.mysql.com/downloads/)
- ✅ **Maven 3+** — [Download](https://maven.apache.org/download.cgi)
- ✅ **Eclipse IDE** (recommended) or any Java IDE

---

### Setup & Run (Eclipse)

**Step 1 — Clone the repository**
```bash
git clone https://github.com/yourusername/smart_attendance_system.git
cd smart_attendance_system
```

**Step 2 — Create MySQL database**

Open MySQL Workbench or your MySQL terminal and run:
```sql
CREATE DATABASE attendance_db;
```

**Step 3 — Set up your configuration file**

> ⚠️ `application.properties` is **gitignored** and will NOT exist after cloning. You must create it from the example template.

Copy the example file:
```bash
# Windows (Command Prompt or PowerShell)
copy src\main\resources\application.properties.example src\main\resources\application.properties

# macOS / Linux
cp src/main/resources/application.properties.example src/main/resources/application.properties
```

Then open `src/main/resources/application.properties` and fill in your values:
```properties
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

**Step 4 — Import into Eclipse**
1. Open Eclipse → `File` → `Import`
2. Select `Maven` → `Existing Maven Projects` → `Next`
3. Browse to the cloned project folder → `Finish`
4. Wait for Maven to download all dependencies (may take a minute)

**Step 5 — Run the application**
1. In Project Explorer, navigate to `src/main/java/com/attendance/app/`
2. Right-click `SmartAttendanceSystemApplication.java`
3. Select `Run As` → `Java Application`
4. Wait for `Started SmartAttendanceSystemApplication` in the console

**Step 6 — Open in browser**
```
http://localhost:8081/login
```

---

### Setup & Run (Terminal / Command Line)

```bash
# 1. Clone the project
git clone https://github.com/yourusername/smart_attendance_system.git
cd smart_attendance_system

# 2. Create MySQL database
mysql -u root -p -e "CREATE DATABASE attendance_db;"

# 3. Copy and configure the properties file
cp src/main/resources/application.properties.example src/main/resources/application.properties
# Then open application.properties and set your MySQL username/password

# 4. Run with Maven
mvn spring-boot:run

# 5. App will be live at:
#    http://localhost:8081/login
```

---

## 🔑 Default Login Credentials

On first startup, the app **automatically creates a default admin account**:

| Field | Value |
|-------|-------|
| **Email** | `wasim@aol.com` |
| **Password** | `Admin@1234` |
| **Role** | `ROLE_ADMIN` |

> ⚠️ **Important:** Change this password immediately after your first login, or customize it in `DataLoader.java` before running for the first time.

> 💡 **First run note:** If you previously ran the app with a different admin email, clear the old record first:
> ```sql
> DELETE FROM users WHERE email = 'old@email.com';
> ```

---

## 👤 Adding a New Admin

**Method 1 — Via Java (Recommended)**

Add a new block in `DataLoader.java`:
```java
if (userRepository.findByEmail("newadmin@email.com").isEmpty()) {
    User newAdmin = new User();
    newAdmin.setEmail("newadmin@email.com");
    newAdmin.setPassword(passwordEncoder.encode("yourpassword"));
    newAdmin.setRole("ROLE_ADMIN");
    userRepository.save(newAdmin);
}
```

**Method 2 — Via MySQL (with pre-generated BCrypt hash)**
```sql
INSERT INTO users (email, password, role)
VALUES (
  'newadmin@email.com',
  '$2a$10$rBxkB2RJkFCMEGKyAOzO6e7kJhpB3U8Rk4M9bGzL1X2Y3W...',
  'ROLE_ADMIN'
);
```
> Use an [online BCrypt generator](https://bcrypt-generator.com/) to create the hash for your desired password.

---

## 📄 Application Pages

| Page | URL | Description |
|------|-----|-------------|
| **Login** | `/login` | Admin authentication page |
| **Dashboard** | `/dashboard` | Live attendance statistics |
| **Students** | `/students` | View, search, manage students |
| **Add Student** | `/students/add` | Form to add a new student |
| **Edit Student** | `/students/edit/{id}` | Form to edit student details |
| **Attendance** | `/attendance` | Mark & view attendance records |
| **Forgot Password** | `/forgot-password` | Request password reset token |
| **Reset Password** | `/reset-password` | Set a new password |
| **Logout** | `/logout` | Terminates session |

---

## 👥 Team

| Person | Role | Responsibility |
|--------|------|---------------|
| **Person 1** | Project Manager | Architecture, MVC setup, project structure |
| **Person 2** | Database Admin | MySQL schema, JPA entities, constraints |
| **Person 3** | Backend Engineer | Controllers, attendance logic, dashboard |
| **Person 4** | Security Analyst | Spring Security, BCrypt, admin setup |
| **Person 5** | Frontend Developer | Thymeleaf pages, CSS theme, mobile UI |

---

## 🏗 Architecture Overview

```
┌─────────────┐     HTTP      ┌──────────────────┐     JPA      ┌──────────┐
│   Browser   │ ────────────► │  Spring Boot App  │ ──────────► │  MySQL   │
│  (Teacher)  │ ◄──────────── │  (Controllers +   │ ◄────────── │   DB     │
└─────────────┘   HTML/View   │   Services)       │  ResultSet  └──────────┘
                              └──────────────────┘
                                    │
                              Spring Security
                              (guards all routes)
```

---

## ⚙️ Key Configuration (`application.properties`)

```properties
# Server
server.port=8081

# Database
spring.datasource.url=jdbc:mysql://localhost:3306/attendance_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect

# Thymeleaf
spring.thymeleaf.cache=false
```

---

## 🔒 Security & GitHub Safety

This project is configured to be **safe to push to a public GitHub repository**:

| File | Status | Reason |
|------|--------|--------|
| `application.properties` | ❌ **Gitignored** | Contains your real DB password — never committed |
| `application.properties.example` | ✅ **Committed** | Safe template with placeholder values |
| `.gitignore` | ✅ **Committed** | Excludes compiled files, IDE configs, secrets |
| `target/` | ❌ **Gitignored** | Compiled bytecode, not needed in repo |

### What to do after cloning
The real `application.properties` is **not included** in the repository. Always copy from the example:
```bash
cp src/main/resources/application.properties.example src/main/resources/application.properties
# Then fill in your own MySQL credentials.
```

> ⚠️ **Never commit** your real `application.properties` file. It is protected by `.gitignore`, but double-check with `git status` before pushing.

---

## 📜 License

This project was built as a college academic project.  
Feel free to use, modify, and learn from this code.

---

<div align="center">

Made with ❤️ by the Smart Attendance Team  
⭐ **Star this repo if it helped you!** ⭐

</div>
