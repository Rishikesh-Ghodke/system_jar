# Assignment 3: MPI (MPJ Express)

## 📌 Problem
Find sum of N elements using multiple processors (MPI).

---

## 📁 Files
- SumMPI.java → Parallel program

---

## ⚙️ Requirements
- Java (JDK 8+)
- MPJ Express library

---

## 🛠 Setup

1. Download MPJ Express
2. Extract it
3. Set environment variable:

Windows:
```
set MPJ_HOME=path_to_mpj
set PATH=%MPJ_HOME%\bin;%PATH%
```

---

## ▶️ Run Steps

### 1. Compile
```
javac -cp %MPJ_HOME%\lib\mpj.jar SumMPI.java
```

### 2. Execute
```
mpjrun.bat -np 4 SumMPI
```

---

## ✅ Output
Each process prints local sum.
Final sum printed by process 0.

Example:
Process 0 local sum = 3  
Process 1 local sum = 7  
Process 2 local sum = 11  
Process 3 local sum = 15  
Total Sum = 36  

---

## 🧠 Explanation

- MPI divides work across processes
- Scatter → distributes data
- Reduce → collects results

---

## 🎯 Viva Questions
- What is MPI?
- What is rank?
- What is communicator?
- Difference between RMI and MPI?

---

## 💡 Tip
Focus on Scatter + Reduce logic for exam.
