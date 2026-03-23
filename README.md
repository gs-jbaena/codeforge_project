# 🚀 CodeForge - Project Management System (Kotlin)

## 📌 Overview

**CodeForge** is a console-based project management system developed in **Kotlin**, designed to demonstrate core programming concepts such as Object-Oriented Programming (OOP), collections, higher-order functions, and null safety.

This project was built as part of an academic exercise focused on applying Kotlin fundamentals in a real-world scenario.

---

## 🎯 Features

* 👨‍💻 Developer management
* 🧩 Task creation (Bug, Feature, Improvement)
* 📌 Task assignment and unassignment
* 🔄 Task status management
* 💬 Comments on tasks
* 📊 Reports and statistics
* 🔍 Advanced queries using higher-order functions

---

## 🧱 Technologies

* Kotlin (JVM)
* IntelliJ IDEA
* Standard Kotlin Library

---

## 📁 Project Structure

```bash
src/
│
├── enums/
│   ├── Status.kt
│   ├── Priority.kt
│   └── Role.kt
│
├── interfaces/
│   └── Assignable.kt
│
├── models/
│   ├── Developer.kt
│   ├── Comment.kt
│   └── Task.kt
│
├── tasks/
│   ├── Bug.kt
│   ├── Feature.kt
│   └── Improvement.kt
│
├── manager/
│   └── ProjectManager.kt
│
└── Main.kt
```

---

## 🧠 Concepts Applied

This project demonstrates:

* ✅ Enum classes with properties
* ✅ Interfaces with default methods
* ✅ Abstract classes
* ✅ Inheritance and polymorphism
* ✅ Data classes (`copy`, `toString`, destructuring)
* ✅ Collections (`MutableList`, `MutableMap`)
* ✅ Higher-order functions:

    * `filter`
    * `map`
    * `groupBy`
    * `sortedBy`
    * `count`
    * `any`
* ✅ Null safety (`?.`, `?:`, `?.let`)
* ✅ Clean and modular architecture

---

## ▶️ How to Run

1. Open the project in **IntelliJ IDEA**
2. Make sure you have **JDK 11 or 17 configured**
3. Locate the file:

```bash
Main.kt
```

4. Run the `main()` function

---

## 🧪 Example Execution Flow

The application performs:

1. Creates a project manager
2. Registers developers
3. Demonstrates data class features
4. Creates tasks (bugs, features, improvements)
5. Assigns tasks to developers
6. Adds comments
7. Updates task statuses
8. Displays task summaries
9. Executes advanced queries
10. Generates a final report

---

## 📊 Sample Output

```text
=== REPORT ===
Total tasks: 7
Total team members: 4

By status:
PENDING: 2
IN_PROGRESS: 3
COMPLETED: 2

⚠️ There are critical pending tasks
```

---

## 📚 Learning Objectives

* Understand Kotlin syntax and best practices
* Apply OOP principles in a real scenario
* Work with collections and functional programming
* Handle nullable values safely
* Structure a scalable Kotlin project

---

## 👨‍🎓 Author

Developed as part of an ESEIT University WorkClass.

---

## 🏁 Final Notes

This project is intended for **educational purposes** and demonstrates a clean and modular approach to building console-based systems in Kotlin.

---
