# ⚙️ Multithreading

<sub>CORE JAVA · CONCURRENT EXECUTION</sub>

Multithreading allows a Java program to run multiple threads of execution. Threads can perform work concurrently, which is useful for tasks that can progress independently or need coordination.

## 🧠 Understand the concept
A thread is an independent path of execution within a process. Java provides the Thread class and Runnable interface for creating tasks. Shared data requires careful coordination to avoid inconsistent results.

## 🎯 What this topic helps you learn
- Understand what a thread represents.
- Start and observe thread execution.
- Explore thread-related methods.
- Coordinate threads that share an object.
- Understand synchronized methods and monitor-based communication.

## 📚 Practice

- [MuthiThreadingDemo.java](MuthiThreadingDemo.java) — basic thread demonstration.
- [Food Preparation and Serving](foodpreparationandserving/README.md) — scenario using wait and notify.

## ⚠️ Important
Thread scheduling is controlled by the runtime and operating system. Output order can vary. Methods such as wait and notify must be used with the object's monitor, and shared conditions should be checked carefully.

## ✅ Learning checklist
- [ ] Explain process and thread at a basic level.
- [ ] Create and start a thread.
- [ ] Describe why shared data needs coordination.
- [ ] Explain synchronized access.
- [ ] Describe the purpose of wait and notify.

[← Repository Home](../../../README.md)