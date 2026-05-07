# Assignment 5: Token Ring Mutual Exclusion

## 📌 Problem
Implement token ring based mutual exclusion algorithm.

---

## 📁 Files
- TokenRing.java → Simulation program

---

## ⚙️ Requirements
- Java (JDK 8 or higher)

---

## ▶️ Run Steps

### 1. Compile
```
javac TokenRing.java
```

### 2. Run
```
java TokenRing
```

---

## ✅ Output
Processes execute critical section one by one.

Example:
Process 0 is executing critical section  
Process 1 is executing critical section  
Process 2 is executing critical section  
...

---

## 🧠 Explanation

- A token circulates among processes
- Only process with token can enter critical section
- Ensures:
  - Mutual Exclusion
  - Fairness
  - No starvation

---

## 🎯 Viva Questions
- What is mutual exclusion?
- What is token ring?
- Advantages of token-based algorithms?
- Difference between centralized and distributed algorithms?

---

## 💡 Tip
Always mention:
Token → Permission to enter critical section
