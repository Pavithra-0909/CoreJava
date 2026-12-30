# 🧵 Java Multithreading — Practice

This package contains introductory Java thread programs and scenario-based exercises that demonstrate concurrent execution and coordination between threads.

## Programs

| Program | Practice Focus |
|---|---|
| [MuthiThreadingDemo.java](MuthiThreadingDemo.java) | Basic thread creation and execution |
| [FoodOrdering.java](FoodOrdering.java) | Food-ordering scenario with thread coordination |
| [Food Preparation and Serving](foodpreparationandserving/) | Multiple food-preparation examples |

## Concepts Practised

- Creating and starting threads.
- Understanding concurrent execution.
- Observing how thread scheduling affects output order.
- Coordinating threads in practical scenarios.
- Exploring inter-thread communication in the scenario exercises.

## Package Structure

```text
multithreading/
├── foodpreparationandserving/
│   ├── FoodPreparation1.java
│   ├── FoodPreparation2.java
│   └── FoodPreparation3.java
├── FoodOrdering.java
└── MuthiThreadingDemo.java
```

Thread scheduling may affect the order of printed messages, so output can vary between executions.

---

[← Back to Core Java Topics](../README.md) · [Repository Home](../../../README.md)