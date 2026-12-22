# 🔌 Interfaces

<sub>OBJECT-ORIENTED JAVA · CONTRACT-BASED DESIGN</sub>

An interface defines a contract that implementing classes agree to follow. Different classes can implement the same behavior in different ways.

## 🧠 Understand the concept
An interface is declared using the interface keyword. A class uses implements to provide implementations for its abstract methods. Interfaces are useful when different classes share a capability without needing the same class hierarchy.

## 🎯 What this topic helps you learn
- Declare and implement interfaces.
- Define common behavior as a contract.
- Create multiple implementations.
- Separate a caller from implementation details.
- Model interchangeable services.

## 🚀 Scenario-based practice
| Scenario | What it represents | Guide |
|---|---|---|
| Cloud Storage Provider | Multiple providers following a common contract | [Open guide](cloudstorageprovider/README.md) |
| Notification Service | Different notification channel implementations | [Open guide](notificationservice/README.md) |
| Payment Gateway | Different payment methods behind one interface | [Open guide](paymentgatewayintegration/README.md) |

## 🧪 How to practise
1. Identify the common capability.
2. Declare its method signatures in an interface.
3. Implement the interface in separate classes.
4. Invoke behavior through the common type.
5. Add another implementation without changing the contract.

## ✅ Learning checklist
- [ ] Explain what an interface represents.
- [ ] Declare an interface.
- [ ] Implement an interface in a class.
- [ ] Use one interface with multiple implementations.
- [ ] Explain how interfaces support flexible design.

[← Repository Home](../../../README.md)