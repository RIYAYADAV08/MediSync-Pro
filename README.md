# 🏥 MediSync Pro

A **Spring Boot REST API** based backend application designed to efficiently manage hospital operations. The system provides CRUD operations for **Departments, Doctors, Patients, Appointments, Medical Records, and Prescriptions** with proper entity relationships, validation, and business logic.

---

# 📌 Project Overview

MediSync Pro is a backend Hospital Management System developed using **Spring Boot**. It helps manage hospital workflows by providing secure REST APIs for departments, doctors, patients, appointments, medical records, and prescriptions.

The application follows a **Layered Architecture (Controller → Service → Repository → Database)** making the code clean, scalable, and easy to maintain.

---

# 🖼️ Application Preview

<p align="center">
    <img src="./MediSyncPro.png" width="700" alt="MediSync Pro">
</p>

---

# 🗂️ ER Diagram

<p align="center">
    <img src="./Untitled.png" width="900" alt="ER Diagram">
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

```text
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
    <img src="./DepatmentRecord.png" width="900">
</p>

---

## Doctor APIs

<p align="center">
    <img src="./DoctorRecord.png" width="900">
</p>

---

## Patient APIs

<p align="center">
    <img src="./PatientRecord.png" width="900">
</p>

---

## Appointment APIs

<p align="center">
    <img src="./AppointmentRecord.png" width="900">
</p>

---

## Medical Record APIs

<p align="center">
    <img src="./MedicalRecord.png" width="900">
</p>

---

## Prescription APIs

<p align="center">
    <img src="./PrescriptionRecord.png" width="900">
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

- Spring Boot
- Spring Data JPA
- Hibernate ORM
- RESTful APIs
- CRUD Operations
- Bean Validation
- Exception Handling
- Layered Architecture
- JPA Entity Relationships
- MySQL Integration

---

# ⚙️ Getting Started

## Clone the Repository

```bash
git clone https://github.com/RIYAYADAV08/MediSync-Pro.git
```

## Configure MySQL

Update your `application.properties` file.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/medisyncpro_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
```

## Run the Application

```bash
mvn spring-boot:run
```

The application will start at:

```
http://localhost:8080
```

---

# 📄 License

This project is developed for learning and portfolio purposes.

---

# 👩‍💻 Author

**Riya Yadav**

**Java Full Stack Developer**

- GitHub: https://github.com/RIYAYADAV08
- LinkedIn: https://www.linkedin.com/in/riyayadav0803

---

⭐ **If you found this project helpful, don't forget to give it a Star!**
