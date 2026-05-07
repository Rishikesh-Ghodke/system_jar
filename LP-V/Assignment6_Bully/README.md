# Assignment 6: Bully Algorithm (Leader Election)

## 📌 Problem
Implement Bully algorithm for leader election in distributed systems.

---

## 📁 Files
- Bully.java → Simulation program

---

## ⚙️ Requirements
- Java (JDK 8 or higher)

---

## ▶️ Run Steps

### 1. Compile
```
javac Bully.java
```

### 2. Run
```
java Bully
```

---

## ✅ Output
Election messages and leader selection.

Example:
Process 2 starts election  
Process 2 sends election message to 3  
Process 3 sends election message to 4  
New Leader is Process 4  

---

## 🧠 Explanation

- Bully algorithm selects highest ID as leader
- If leader fails → election triggered
- Higher ID processes dominate election

---

## 🎯 Viva Questions
- What is Bully algorithm?
- What is leader election?
- Difference between Bully and Ring algorithm?

---

## 💡 Tip
Always mention:
Highest ID alive process becomes leader
