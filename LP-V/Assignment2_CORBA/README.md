# CORBA Assignment (Distributed Systems)

## 📌 Problem
Implement distributed communication using CORBA (Hello World example).

---

## ⚠️ IMPORTANT NOTE
CORBA is removed from Java 11 and above.

👉 You MUST use Java 8 to run this project.

---

## 📁 Files Included
- Hello.idl → Interface Definition Language file
- HelloServer.java → Server implementation
- HelloClient.java → Client program

---

## ⚙️ How to Run (Java 8 Required)

### 1. Generate Java files from IDL
```
idlj -fall Hello.idl
```

---

### 2. Compile all files
```
javac *.java HelloApp/*.java
```

---

### 3. Start ORBD (Naming Service)
```
orbd -ORBInitialPort 1050
```

---

### 4. Run Server
```
java HelloServer -ORBInitialPort 1050 -ORBInitialHost localhost
```

---

### 5. Run Client
```
java HelloClient -ORBInitialPort 1050 -ORBInitialHost localhost
```

---

## ✅ Output
```
Hello World from CORBA
```

---

## 🧠 Explanation

### What is CORBA?
CORBA (Common Object Request Broker Architecture) is used for communication between applications written in different languages.

### Key Components:
- IDL → Interface definition
- ORB → Communication middleware
- Stub & Skeleton → Communication handlers

### Flow:
Client → ORB → Server → Response

---

## 🎯 Viva Questions
- What is CORBA?
- What is IDL?
- What is ORB?
- Difference between RMI and CORBA?

---

## 💡 Tip
Write IDL + Server + Client properly in exam. Focus on concept even if execution is not possible.
