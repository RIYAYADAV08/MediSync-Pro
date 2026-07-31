# 🏥 MediSync Pro

A **Spring Boot REST API** based backend application designed to efficiently manage hospital operations. The system provides CRUD operations for **Departments, Doctors, Patients, Appointments, Medical Records, and Prescriptions** with proper entity relationships, validation, and business logic.

---

## 📌 Project Overview

**MediSync Pro** is a backend Hospital Management System developed using **Spring Boot**. It helps manage hospital workflows by providing secure REST APIs for departments, doctors, patients, appointments, medical records, and prescriptions.

The application follows a **Layered Architecture (Controller → Service → Repository → Database)**, making the code clean, scalable, and easy to maintain.

---

## 🖼️ Application Preview

<p align="center">
  <img src="https://raw.githubusercontent.com/RIYAYADAV08/MediSync-Pro/main/images/MediSyncPro.png" width="700" alt="MediSync Pro">
</p>

---

## 🗂️ ER Diagram

<p align="center">
  <img src="https://raw.githubusercontent.com/RIYAYADAV08/MediSync-Pro/main/images/ER-Diagram.png" width="900" alt="ER Diagram">
</p>

---

# ✨ Features

- Department Management
- Doctor Management
- Patient Management
- Appointment Scheduling
- Medical Record Management
- Prescription Management
- CRUD Operations
- RESTful API Development
- Bean Validation
- Global Exception Handling
- Entity Relationship Mapping
- MySQL Database Integration

---

# 📂 Modules

- Department Controller
- Doctor Controller
- Patient Controller
- Appointment Controller
- Medical Record Controller
- Prescription Controller

---

# 🛠️ Tech Stack

| Technology | Purpose |
|------------|---------|
| Java | Programming Language |
| Spring Boot | Backend Framework |
| Spring Data JPA | Data Access Layer |
| Hibernate | ORM Framework |
| MySQL | Relational Database |
| Maven | Dependency Management |
| REST APIs | Backend Communication |
| Postman | API Testing |
| IntelliJ IDEA | Development IDE |

---

# 🏗️ Project Architecture

```
                Client (Postman)

                       │

                       ▼

                REST Controllers

                       │

                       ▼

                Service Layer

                       │

                       ▼

              Repository Layer

                       │

                       ▼

                 MySQL Database
```

---

# 📸 API Screenshots

## Department APIs

<p align="center">
<img src="https://raw.githubusercontent.com/RIYAYAVAD08/MediSync-Pro/main/images/DepartmentRecord.png">
</p>

---

## Doctor APIs

<p align="center">
<img src="https://raw.githubusercontent.com/RIYAYADAV08/MediSync-Pro/main/images/DoctorRecord.png">
</p>

---

## Patient APIs

<p align="center">
<img src="https://raw.githubusercontent.com/RIYAYADAV08/MediSync-Pro/main/images/PatientRecord.png">
</p>

---

## Appointment APIs

<p align="center">
<img src="https://raw.githubusercontent.com/RIYAYADAV08/MediSync-Pro/main/images/AppointmentRecord.png">
</p>

---

## Medical Record APIs

<p align="center">
<img src="https://raw.githubusercontent.com/RIYAYADAV08/MediSync-Pro/main/images/MedicalRecord.png">
</p>

---

## Prescription APIs

<p align="center">
<img src="https://raw.githubusercontent.com/RIYAYADAV08/MediSync-Pro/main/images/PrescriptionRecord.png">
</p>

---

# 🚀 REST API Endpoints

| Module | Endpoint |
|---------|----------|
| Department | `/api/departments` |
| Doctor | `/api/doctors` |
| Patient | `/api/patients` |
| Appointment | `/api/appointments` |
| Medical Record | `/api/medical-records` |
| Prescription | `/api/prescriptions` |

---

# 📖 Key Concepts Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate ORM
- Layered Architecture
- RESTful APIs
- CRUD Operations
- Bean Validation
- Exception Handling
- JPA Entity Relationships
- MySQL Integration

---

# ⚙️ Getting Started

## 1️⃣ Clone the Repository

```bash
git clone https://github.com/RIYAYADAV08/MediSync-Pro.git
```

---

## 3️⃣ Configure MySQL

Update your `application.properties` file.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/medisyncpro_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
```

---

## 4️⃣ Run the Application

```bash
mvn spring-boot:run
```

The application will start at:

```
http://localhost:8080
```


---

# 📄 License

This project is developed for learning, portfolio, and educational purposes.

---

# 👩‍💻 Author

## Riya Yadav

**Java Full Stack Developer**

- **GitHub:** https://github.com/RIYAYADAV08
- **LinkedIn:** https://www.linkedin.com/in/riyayadav0803

---

⭐ **If you found this project helpful, don't forget to give it a Star!**
