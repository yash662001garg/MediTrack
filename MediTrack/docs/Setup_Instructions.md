
# Setup Instructions — MediTrack (Java 21)

### **1. Install Java 21**
Download from:
https://adoptium.net

Verify installation:
```
java -version
```

---

### **2. Download Project**
Extract:
```
MediTrack/
```

---

### **3. Compile**
Navigate to src folder:
```
cd MediTrack/src/main/java
javac com/yash/meditrack/**/*.java
```

---

### **4. Run Main Program**
```
java com.yash.meditrack.Main
```

---

### **5. Run TestRunner**
```
cd MediTrack/src/test
javac -cp ../main/java TestRunner.java
java -cp ../main/java: TestRunner
```

---

### **6. Persistence Files**
The app auto-creates and updates `.ser` files in:

```
MediTrack/data/
```

---

### **7. Cleanup**
To reset app data:
Delete `.ser` files inside `/data`.

---

### **8. Recommended Tools**
- IntelliJ IDEA  
- VS Code + Java Pack  
- Eclipse  

---

You're all set! 🚀
