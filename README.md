# Difference-Objects-Classes

CSC272 Advanced Programming in Java, Discussion 1.

A class defines the information an object stores and the actions it can perform. An object is an individual instance of a class. Each object can use the methods defined by its class and holds its own values for its instance fields.

The `BankAccount` class defines a balance and methods to deposit money and read the balance. The program creates two objects from that class. Checking starts at $100, and savings starts at $200. Depositing $50 into checking brings its balance to $150. Savings stays at $200 because each object has its own balance.

## Run the example

With Java 11 or later, run this from the repository folder.

```sh
java Main.java
```

```text
Checking: $150
Savings: $200
```
