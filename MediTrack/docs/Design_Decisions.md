
# Design Decisions — MediTrack

This document explains why the architecture is structured the way it is.

---

## 1. Package Structure
```
entity/        → Core domain models  
service/       → Business logic  
util/          → Helpers (IdGenerator, Validator, DataStore…)  
exception/     → Custom error types  
interfacepkg/  → Contracts for behavior  
constants/     → Shared constants  
```
Separation of concerns improves readability and maintainability.

---

## 2. Serialization-Based Persistence
Chosen because:
- Lightweight  
- No DB setup required  
- Perfect for beginner/intermediate OOP projects  
- Maintains object graphs easily  

---

## 3. DataStore Abstraction
Instead of scattering file operations:
- `DataStore` handles all load/save calls
- Services work with in-memory lists

Benefits:
- Cleaner service logic  
- Easy to switch to a database later  

---

## 4. Services (Option A – Simple CRUD)
Focused on clarity:
- Add / list / search / find by ID  
- Minimal business rules  
- Good learning structure  

---

## 5. Entities
Each model is Serializable for persistence.
`BillSummary` is **immutable**, reflecting real-world invoice summaries that shouldn’t change.

---

## 6. Utilities
- `Validator` prevents inconsistent data  
- `IdGenerator` ensures unique IDs  
- `CSVUtil` future-proofs for CSV import/export  
- `DateUtil` standardizes formatting  

---

## 7. TestRunner
Purposely manual:
- No JUnit  
- Simple executable demonstration  
- Clear walkthrough of system features  

---

## 8. Possible Enhancements
- Prevent appointment conflicts  
- Introduce billing system & reports  
- Replace serialization with SQLite/PostgreSQL  
- Convert to Spring Boot REST API  
- Create GUI using JavaFX  

---

MediTrack balances **simplicity**, **clarity**, and **realistic design**, ideal for learning and mentorship.
