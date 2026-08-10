# 🏥 Healthcare Appointment System

A Java-based healthcare appointment management system designed to simplify doctor-patient scheduling while preventing appointment conflicts and managing fully booked time slots through a waitlist.

This project demonstrates practical application of **Object-Oriented Programming, data persistence, exception handling, validation, and queue-based scheduling logic**.

---

## 📌 Overview

Managing healthcare appointments requires more than simply storing bookings. The system needs to ensure that doctors are not double-booked, appointment times are validated, and patients have an alternative when a preferred slot is unavailable.

The **Healthcare Appointment System** addresses these requirements by providing a structured system for managing doctors, patients, appointments, and waitlists.

### 🎯 Key Objectives

* Manage doctor and patient information
* Schedule appointments efficiently
* Prevent conflicting appointments
* Validate available time slots
* Handle fully booked slots through a waitlist
* Persist application data between sessions
* Handle invalid operations gracefully

---

## ✨ Features

### 👨‍⚕️ Doctor Management

* Add and manage doctors
* Store doctor information using an object-oriented model
* Associate doctors with appointments

### 🧑‍🤝‍🧑 Patient Management

* Register patients
* Maintain patient information
* Associate patients with appointments

### 📅 Appointment Scheduling

* Book appointments for specific doctors and time slots
* Validate appointment availability
* Prevent double-booking of doctors
* Manage appointment information

### ⏳ Waitlist Management

* Automatically handle fully booked slots
* Maintain waiting patients using a **Queue**
* Demonstrates FIFO-based waitlist management

### 💾 Data Persistence

* Save application data using Java File I/O
* Load previously stored data when the application starts
* Allows data to persist between executions

### ⚠️ Exception Handling

* Custom exception handling for invalid operations
* Prevent invalid appointment operations
* Provide controlled error handling instead of application crashes

---

## 🏗️ Project Architecture

The system follows an object-oriented design with clearly separated responsibilities.

```text
Person
├── Doctor
└── Patient

Appointment
QueueManager
Main
```

### Core Classes

| Class          | Responsibility                                  |
| -------------- | ----------------------------------------------- |
| `Person`       | Base class containing common person information |
| `Doctor`       | Represents doctors and their details            |
| `Patient`      | Represents registered patients                  |
| `Appointment`  | Handles appointment information and scheduling  |
| `QueueManager` | Manages the appointment waitlist                |
| `Main`         | Application entry point and program flow        |

---

## 🧠 Key Concepts Demonstrated

### Object-Oriented Programming

* **Inheritance** — `Doctor` and `Patient` inherit from `Person`
* **Encapsulation** — Data and related operations are organized within classes
* **Abstraction** — Complex scheduling operations are separated from the main application flow
* **Polymorphism** — Object-oriented structures allow related entities to be handled consistently

### Data Structures

* **Queue** for FIFO-based waitlist management

### File Handling

* Reading and writing application data using Java File I/O

### Exception Handling

* Custom exceptions
* Validation of invalid operations
* Controlled error handling

---

## 🛠️ Technologies Used

* **Java**
* **JavaFX** *(optional GUI support)*
* **Java File I/O**
* **Object-Oriented Programming**
* **Queue / Data Structures**
* **Exception Handling**

---

## 🚀 Getting Started

### Prerequisites

* Java JDK installed
* Java-compatible development environment

### Clone the Repository

```bash
git clone https://github.com/HusainMain/Healthcare_Appointment_System.git
cd Healthcare_Appointment_System
```

### Compile the Project

```bash
javac *.java
```

### Run the Application

```bash
java Main
```

---

## 🖥️ JavaFX Setup

If using the optional JavaFX interface:

1. Install the JavaFX SDK.
2. Configure the JavaFX library path.
3. Add the required VM options:

```bash
--module-path "path/to/javafx/lib" --add-modules javafx.controls,javafx.fxml
```

---

## 🔄 Appointment Workflow

```text
Register Patient
       ↓
Select Doctor
       ↓
Select Time Slot
       ↓
Check Availability
       ↓
 ┌───────────────┐
 │ Slot Available│
 └───────┬───────┘
         ↓
   Book Appointment

If unavailable
       ↓
Add Patient to Waitlist
       ↓
Queue Management
```

This ensures that a doctor cannot be assigned to multiple patients for the same time slot.

---

## 🔮 Future Enhancements

The current implementation can be extended into a complete web-based healthcare management platform.

Planned improvements include:

* 🖥️ Full graphical user interface
* 🗄️ Database integration
* 🌐 Web-based online booking
* 🔐 User authentication and role-based access
* 📱 Appointment notifications
* 📧 Email reminders
* 📊 Appointment analytics and reports
* ☁️ Cloud deployment
* 📱 Patient-facing booking interface

---

## 📚 Learning Outcomes

Through this project, the following practical concepts were implemented:

* Designing an object-oriented application
* Modeling real-world entities using classes
* Implementing appointment validation logic
* Preventing scheduling conflicts
* Applying queues to real-world waitlist management
* Persisting data using file handling
* Handling exceptional conditions safely
* Structuring a maintainable Java application

---

## 👨‍💻 Author

**Husain Bardanwala**

Computer Engineering Student

---

## 📜 License

This project was developed for educational purposes.
