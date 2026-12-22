# 📦 Product Inventory Management System

A multi-class exercise that combines arrays of objects, validation, and custom exceptions.

## Scenario

An inventory stores a limited number of products. Operations must validate product details, prevent duplicate identifiers, check available stock, and report when a requested product cannot be found.

## Class guide

- [Product.java](Product.java) — product data model.
- [Inventory.java](Inventory.java) — inventory operations and validation.
- [InvalidProductException.java](InvalidProductException.java) — invalid product or inventory input.
- [InsufficientStockException.java](InsufficientStockException.java) — insufficient quantity for a sale.
- [ProductNotFoundException.java](ProductNotFoundException.java) — missing product condition.
- [Main.java](Main.java) — example entry point.

## Concepts practised

- Storing objects in an array
- Tracking the number of occupied positions
- Validating values before changing state
- Throwing custom exceptions for specific failure cases
- Separating model, inventory logic, and program execution

## Suggested test cases

1. Add a valid product.
2. Attempt to add a product with invalid details.
3. Try adding a duplicate product ID.
4. Sell a quantity within available stock.
5. Try selling more than the available quantity.
6. Search for a product ID that does not exist.

[← Back to Exception Handling](../README.md) · [Repository Home](../../../../../../README.md)
