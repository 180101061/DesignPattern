# 🎯 Strategy Design Pattern - Complete End-to-End Learning (Java)

## 📘 1. What is the Strategy Design Pattern?

The **Strategy Pattern** is a behavioral design pattern that allows you to define a **family of algorithms**, encapsulate each one, and make them **interchangeable**. It lets the algorithm vary **independently** from clients that use it.

> ✅ Instead of implementing a single algorithm directly, the code receives run-time instructions about which algorithm to use.

---

## 🚗 2. Real-world Analogy

Imagine a **navigation app** (like Google Maps):

- The app can provide directions by **car**, **bike**, **walk**, or **public transport**.
- Each mode has a different strategy to calculate the route.
- You can **switch** strategies at runtime depending on user preference.

---

## 🧾 3. Structure of the Strategy Pattern

- **Strategy Interface** – Common interface for all strategies.
- **Concrete Strategies** – Implementations of different strategies.
- **Context** – Maintains a reference to a Strategy object and delegates it.

---

## 🎯 4. When to Use Strategy Pattern

- When you need different variants of an algorithm.
- When algorithms are frequently changed or updated.
- To avoid multiple conditional (`if-else`) statements.
- To follow the **Open/Closed Principle**.

---

## ✅ 5. Benefits of Strategy Pattern

- **Encapsulates** algorithms.
- Promotes **code reusability** and **clean separation** of concerns.
- Easier to **unit test** individual strategies.
- Enables **dynamic behavior change** at runtime.

---

## ⚠️ 6. Drawbacks of Strategy Pattern

- Can lead to **many small classes**.
- Clients must understand how strategies differ.
- Slight overhead in delegating tasks to strategy classes.

---

## 🧩 7. Strategy vs Other Design Patterns

| Pattern         | Key Difference                                                   |
|----------------|-------------------------------------------------------------------|
| **Strategy**    | Focuses on algorithms – interchangeable behavior                 |
| **State**       | Focuses on states – object's behavior changes based on state     |
| **Decorator**   | Adds functionality dynamically without altering original class   |
| **Template Method** | Uses inheritance; strategy uses composition               |

---

## 🎤 8. Interview Questions (with Answers)

### Q1. What is the Strategy Design Pattern?

> It's a behavioral pattern that defines a family of algorithms, encapsulates them, and allows them to be interchangeable at runtime.

---

### Q2. Why would you use Strategy Pattern instead of if-else?

> To reduce complexity, improve maintainability, follow Open/Closed Principle, and encapsulate logic cleanly.

---

### Q3. How does Strategy pattern relate to Open/Closed Principle?

> You can add new strategies (algorithms) without changing the existing code, hence it's open for extension but closed for modification.

---

### Q4. What is the difference between Strategy and State patterns?

> Both use composition, but Strategy is for interchangeable algorithms while State is for managing internal state transitions of an object.

---

### Q5. Can you use Strategy with Lambda in Java 8+?

> Yes! Since Strategy is a functional interface, you can pass lambdas as strategies in Java 8+.

---

### Q6. Is Strategy pattern only useful for payment or routing systems?

> No, it's widely applicable — sorting algorithms, validation logic, data compression, logging strategies, AI behaviors in games, etc.

---

## 🧠 Pro Tip

> If you find yourself writing `if (type == A)` … `else if (type == B)`, that's a hint that the Strategy Pattern could simplify your design.

---

