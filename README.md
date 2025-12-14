# MediTrack — Clinic & Appointment Management System

### Java 21 • Serialization Persistence • Core OOP Project

---

## 📘 Project Overview

MediTrack is a modular clinic management system built in **Core Java (Java 21)**.  
It demonstrates clean OOP design, services, utilities, serialization, manual testing,  
and simple CRUD workflows for Doctors, Patients, and Appointments.

This project is designed for learning, mentorship, and portfolio building.

---

## 📁 Project Structure

```
MediTrack/
├── src/
│   ├── main/java/com/yash/meditrack/
│   │   ├── Main.java
│   │   ├── constants/
│   │   ├── entity/
│   │   ├── service/
│   │   ├── util/
│   │   ├── exception/
│   │   └── interfacepkg/
│   └── test/
│       └── TestRunner.java
├── data/               # Serialized database files (.ser)
├── docs/
│   ├── JVM_Report.md
│   ├── Setup_Instructions.md
│   └── Design_Decisions.md
└── README.md
```

---

## ▶️ How to Run the Project

### **Using terminal**

```
cd MediTrack/src/main/java
javac com/yash/meditrack/**/*.java
java com.yash.meditrack.Main
```

### **Run TestRunner for a full system demonstration**

```
cd MediTrack/src/test
javac -cp ../main/java com/yash/meditrack/test/TestRunner.java
java -cp ../main/java:. com.yash.meditrack.test.TestRunner
```

---

## 💾 Data Persistence (Serialization)

All data (Doctors, Patients, Appointments) is stored in:

```
data/doctors.ser  
data/patients.ser  
data/appointments.ser
```

Each service updates its storage automatically after CRUD operations.

---

## 🧪 Sample TestRunner Output

```
=== Running MediTrack Manual Tests ===

Doctors:
[Doctor] ID=..., Name=Dr. John, Age=45, Phone=9876543210, Specialization=Cardiology
[Doctor] ID=..., Name=Dr. Emily, Age=38, Phone=9876501234, Specialization=Dermatology

Patients:
[Patient] ID=..., Name=Alice, Age=30, Phone=9991112222, History=Allergies
[Patient] ID=..., Name=Bob, Age=25, Phone=8882223333, History=Asthma

Appointments:
[Appointment] ID=..., DoctorID=..., PatientID=..., Time=25-01-2025 11:00, Notes=Routine checkup
[Appointment] ID=..., DoctorID=..., PatientID=..., Time=26-01-2025 14:00, Notes=Skin rash

=== TestRunner Completed ===
```

---

## 🧠 Future Enhancements

- Bill generation + billing summary
- Avoid appointment conflicts
- CSV import/export for bulk data
- REST API version using Spring Boot
- GUI using JavaFX

---

## 👨‍💻 Author

Generated as part of a guided Java mentorship system.  
Package namespace: `com.yash.meditrack`

Enjoy coding! 🚀
