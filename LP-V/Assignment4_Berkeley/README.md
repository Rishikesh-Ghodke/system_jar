# Assignment 4: Berkeley Algorithm (Clock Synchronization)

## 📌 Problem
Implement Berkeley algorithm for clock synchronization.

---

## 📁 Files
- master.py → Master node
- client.py → Client node

---

## ⚙️ Requirements
- Python 3

---

## ▶️ Run Steps

### 1. Open 3 terminals

### Terminal 1:
```
python master.py
```

### Terminal 2:
```
python client.py
```

### Terminal 3:
```
python client.py
```

---

## ✅ Output
Master calculates average time and sends adjustment to clients.

Example:
Average time: XXXXX  
Adjust clock by: +0.5  

---

## 🧠 Explanation

- One node acts as master
- Master collects time from clients
- Calculates average time
- Sends adjustment to each client

---

## 🎯 Viva Questions
- What is clock synchronization?
- What is Berkeley algorithm?
- Difference between internal and external synchronization?

---

## 💡 Tip
Always mention:
Master computes average and synchronizes all nodes
