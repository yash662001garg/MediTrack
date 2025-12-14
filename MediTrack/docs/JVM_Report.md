
# JVM Report — MediTrack System (Java 21)

This document explains how the Java Virtual Machine executes the MediTrack application.

---

## 1. Class Loading
The JVM loads `.class` files via the ClassLoader subsystem:
- **Bootstrap ClassLoader** loads core Java classes.
- **Platform ClassLoader** loads extension libraries.
- **Application ClassLoader** loads MediTrack classes from `src/main/java`.

---

## 2. Runtime Data Areas
### **Heap**
Stores objects such as:
- Doctor
- Patient
- Appointment
- Lists from DataStore

### **Stack**
Each thread gets its own stack holding:
- Local variables
- References
- Method frames

### **Method Area**
Holds:
- Class metadata
- Constant pool
- Static variables

### **PC Register**
Tracks the executing instruction per thread.

---

## 3. Execution Engine
### **Interpreter**
Executes bytecode line-by-line.

### **JIT Compiler (Java 21)**
Frequently executed code is compiled into native code for performance.

### **Garbage Collector**
Uses modern G1GC or ZGC (Java 21 highly optimized).

---

## 4. MediTrack Execution Flow
1. `Main.main()` runs.
2. `DataStore.init()` loads serialized `.ser` files.
3. Services interact with in-memory lists.
4. On CRUD updates:
   - Updated objects → serialized to `.ser`.

---

## 5. Serialization Behavior
JVM converts Java objects into byte streams.
Stored files:
```
doctors.ser  
patients.ser  
appointments.ser
```

---

## 6. Java 21 Features Used
- Updated standard libraries
- Switch improvements (optional)
- Modern GC defaults

---

## 7. Conclusion
The MediTrack system efficiently uses JVM memory and serialization to provide a lightweight, persistent clinic management solution.
