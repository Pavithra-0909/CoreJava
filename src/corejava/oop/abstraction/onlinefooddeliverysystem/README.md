# 🍕 Online Food Delivery System

A small scenario used to practise abstraction through a restaurant and food-preparation example.

## Concept: Abstraction

Abstraction focuses on **what an object does**, while hiding the details of how that work is carried out. In Java, an abstract class can define shared state and concrete methods while leaving selected behavior to subclasses.

## How the scenario is structured

- [Restaurant.java](Restaurant.java) — abstract parent type with shared restaurant details and an abstract food-preparation operation.
- [Bakery.java](Bakery.java) — specialized restaurant implementation.
- [BiryaniRestaurant.java](BiryaniRestaurant.java) — specialized restaurant implementation.
- [PizzaRestaurant.java](PizzaRestaurant.java) — specialized restaurant implementation.
- [PreparationMain.java](PreparationMain.java) — execution class for the example.

## What this exercise helps practise

- Declaring an abstract class
- Defining an abstract method
- Providing implementations in child classes
- Sharing common fields and concrete behavior
- Using a common parent type for different restaurant types

## Try next

Add another restaurant type and implement its own food-preparation behavior without changing the common parent design.

[← Back to Abstraction](../README.md) · [Repository Home](../../../../../README.md)
