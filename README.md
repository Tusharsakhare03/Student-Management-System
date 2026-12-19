<div align="center">
 
# 🎓 Student Management System
 
**A simple, clean CRUD application to manage student records, built with Java, Spring Boot and MySQL.**
 
![Java](https://img.shields.io/badge/Java-17+-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.x-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-blue?style=for-the-badge)
 
</div>
 
---
 
## 📖 About the Project
 
The **Student Management System** helps a school or college replace paper registers and scattered Excel sheets with one organised, searchable database.
 
With it you can **add, view, update and delete** student records through a REST API backed by a MySQL database. The project follows a clean layered architecture, so it is easy to read, test and extend.
 
> 💡 **Who is this for?** Students learning Spring Boot, beginners who want a real CRUD project, and anyone who needs a starting point for a larger school-management app.
 
---
 
## ✨ Features
 
| Feature | Description |
|---|---|
| ➕ **Add Student** | Create a new student record |
| 📋 **View Students** | List all students or fetch one by ID |
| ✏️ **Update Student** | Edit an existing student's details |
| 🗑️ **Delete Student** | Remove a student record |
| 💾 **Persistent Storage** | All data is saved in a MySQL database |
| 🧱 **Layered Design** | Controller → Service → Repository → Database |
 
---
 
## 🛠️ Tech Stack
 
| Layer | Technology |
|---|---|
| Language | Java |
| Framework | Spring Boot |
| Data Access | Spring Data JPA (Hibernate) |
| Database | MySQL |
| Build Tool | Maven (Maven Wrapper included) |
| API Testing | Postman |
 
---
 
## 🗃️ Database Design
 
```mermaid
erDiagram
    STUDENT {
        bigint id PK "Auto-generated"
        varchar first_name
        varchar last_name
        varchar email
        varchar course
    }
```
 
---
 
## 📂 Project Structure
 
```
Student-Management-System
├── .mvn/wrapper/                      # Maven wrapper files
├── src
│   ├── main
│   │   ├── java/com/CrudApplication/StudentManagement
│   │   │   ├── StudentManagementApplication.java   # Entry point
│   │   │   ├── controller/                         # REST endpoints
│   │   │   ├── service/                            # Business logic
│   │   │   ├── repository/                         # Database access
│   │   │   └── entity/                             # Student model
│   │   └── resources
│   │       └── application.properties              # DB configuration
│   └── test/                                       # Unit tests
├── pom.xml                                         # Dependencies
├── mvnw / mvnw.cmd                                 # Maven wrapper scripts
└── README.md
```
---
 
## 🚀 Getting Started
 
### Prerequisites
 
Make sure you have these installed:
 
- ☕ **JDK 17** or higher
- 🐬 **MySQL 8** (running locally)
- 🔧 **Git**
- (Optional) **Postman** to test the API
 
### 1️⃣ Clone the repository
 
```bash
git clone https://github.com/Tusharsakhare03/Student-Management-System.git
cd Student-Management-System
```
 
### 2️⃣ Create the database
 
Open MySQL and run:
 
```sql
CREATE DATABASE student_db;
```
 
### 3️⃣ Configure the database connection
 
Edit `src/main/resources/application.properties`:
 
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_db
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD
 
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```
 
> ⚠️ **Never commit your real password to GitHub.** Keep it local or use environment variables.
 
### 4️⃣ Run the application
 
**Windows:**
```bash
mvnw.cmd spring-boot:run
```
 
**Mac / Linux / Git Bash:**
```bash
./mvnw spring-boot:run
```
 
The server starts at **http://localhost:8080** 🎉
 
---
 
## 🔌 API Endpoints
 
Base URL: `http://localhost:8080/api/students`
 
| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/students` | Add a new student |
| `GET` | `/api/students` | Get all students |
| `GET` | `/api/students/{id}` | Get one student by ID |
| `PUT` | `/api/students/{id}` | Update a student |
| `DELETE` | `/api/students/{id}` | Delete a student |
 
### Sample request: Add a student
 
`POST /api/students`
 
```json
{
  "firstName": "Tushar",
  "lastName": "Sakhare",
  "email": "tushar@example.com",
  "course": "Computer Science"
}
```
 
### Sample response
 
```json
{
  "id": 1,
  "firstName": "Tushar",
  "lastName": "Sakhare",
  "email": "tushar@example.com",
  "course": "Computer Science"
}
```
 
---
 
## 🔄 How a Request Flows
 
```mermaid
sequenceDiagram
    participant U as User (Postman)
    participant C as Controller
    participant S as Service
    participant R as Repository
    participant DB as MySQL
 
    U->>C: POST /api/students (JSON)
    C->>S: saveStudent(student)
    S->>R: save(student)
    R->>DB: INSERT INTO student
    DB-->>R: Saved row
    R-->>S: Student object
    S-->>C: Student object
    C-->>U: 200 OK + JSON
```

 
## 🤝 Contributing
 
Contributions are welcome!
 
1. Fork the project
2. Create your branch: `git checkout -b feature/my-feature`
3. Commit your changes: `git commit -m "Add my feature"`
4. Push the branch: `git push origin feature/my-feature`
5. Open a Pull Request
 
---
 
## 👨‍💻 Author
 
**Tushar Sakhare**
GitHub: [@Tusharsakhare03](https://github.com/Tusharsakhare03)
 
---
 
<div align="center">
 
⭐ If you found this project helpful, please give it a star! ⭐
 
</div>
 
