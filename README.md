# Employee Management System (EMS)

A full-stack Employee Management System built using **Spring Boot**, **React.js**, **MySQL**, and **JWT Authentication**. The application helps organizations manage employees, departments, roles, attendance, and user authentication through a modern web interface.

---

## 🚀 Features

### Authentication & Authorization

* User Registration & Login
* JWT-based Authentication
* Role-Based Access Control (Admin/User)
* Secure API Endpoints

### Employee Management

* Add Employee
* Update Employee Details
* Delete Employee
* View Employee List
* Search Employees

### Department Management

* Create Departments
* Assign Employees to Departments
* View Department Details

### Dashboard

* Employee Statistics
* Department Overview
* Quick Actions

---

## 🛠 Tech Stack

### Backend

* Java 17
* Spring Boot
* Spring Security
* Spring Data JPA
* JWT Authentication
* Maven

### Frontend

* React.js
* React Router
* Axios
* Bootstrap / Material UI

### Database

* MySQL

---

## 📂 Project Structure

```text
employee-management-system/
│
├── backend/
│   ├── src/
│   ├── pom.xml
│  
│
├── frontend/
│   ├── src/
│   ├── package.json
│
│
└── README.md
```

---

## ⚙️ Installation

### 1. Clone Repository

```bash
git clone https://github.com/your-username/employee-management-system.git
cd employee-management-system
```

### 2. Setup Database

Create a MySQL database:

```sql
CREATE DATABASE ems_db;
```

Update `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ems_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
```

### 3. Run Backend

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

Backend will start at:

```text
http://localhost:8080
```

### 4. Run Frontend

```bash
cd frontend
npm install
npm start
```

Frontend will start at:

```text
http://localhost:3000
```

---

## 🔗 API Endpoints

### Authentication

| Method | Endpoint           | Description   |
| ------ | ------------------ | ------------- |
| POST   | /api/auth/register | Register User |
| POST   | /api/auth/login    | Login User    |

### Employees

| Method | Endpoint            | Description        |
| ------ | ------------------- | ------------------ |
| GET    | /api/employees      | Get All Employees  |
| GET    | /api/employees/{id} | Get Employee By ID |
| POST   | /api/employees      | Create Employee    |
| PUT    | /api/employees/{id} | Update Employee    |
| DELETE | /api/employees/{id} | Delete Employee    |

---

## 🔒 Security

* JWT Token Authentication
* Password Encryption using BCrypt
* Protected Routes
* Role-Based Access Control

---

## 📸 Screenshots

Add screenshots inside the `docs/images` folder and reference them here.

```markdown
![Dashboard](docs/images/dashboard.png)
![Employees](docs/images/employees.png)
```

---

## 🧪 Future Enhancements

* Attendance Management
* Leave Management
* Payroll System
* Email Notifications
* File Uploads
* Docker Deployment
* CI/CD Pipeline

---

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Commit changes
4. Push to your branch
5. Create a Pull Request

---

## 📄 License

This project is licensed under the MIT License.

---

## 👨‍💻 Author

Akshay

Full Stack Developer | Java | Spring Boot | React.js
