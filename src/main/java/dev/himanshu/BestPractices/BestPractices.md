# Java Design Principles and Concurrency Locks

This document covers key software development principles and important concurrency locks in Java.

---

## 🧠 DRY – Don’t Repeat Yourself

> “Every piece of knowledge must have a single, unambiguous, authoritative representation within a system.”  
> — *The Pragmatic Programmer*

### 🔍 Meaning:
Avoid code duplication. Refactor repeated logic into reusable methods or modules.

### ✅ Why?
- Easier to maintain
- Fewer bugs
- Better reuse and modularity

### ❌ Bad Example:
```java
double area1 = width * height;
double area2 = width * height;
