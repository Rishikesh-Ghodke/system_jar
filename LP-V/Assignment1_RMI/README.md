# RMI Assignment (Distributed Systems)

## 📌 Problem
Implement client-server communication using Java RMI.

---

## 📁 Files Included
- AddServerIntf.java → Remote Interface
- AddServerImpl.java → Implementation
- AddServer.java → Server
- AddClient.java → Client

---

## ⚙️ How to Run

### 1. Compile
```
javac *.java
```

### 2. Generate Stub
```
rmic AddServerImpl
```

### 3. Start RMI Registry
```
rmiregistry
```

### 4. Run Server
```
java AddServer
```

### 5. Run Client
```
java AddClient 127.0.0.1 10 20
```

---

## ✅ Output
```
Sum = 30.0
```

---

## 🧠 Explanation

### What is RMI?
Remote Method Invocation allows a Java program to call methods of another program running on a different machine.

### Components:
- Remote Interface → Defines methods
- Implementation → Actual logic
- Server → Registers object
- Client → Calls remote method

### Flow:
Client → Stub → Network → Server → Result → Client

---

## 🎯 Viva Questions
- What is RMI?
- What is Stub?
- Why RemoteException?
- Why UnicastRemoteObject?

---

## 💡 Tip
Always remember 4 files + steps. This question is frequently asked in exams.
