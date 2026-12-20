# E-Commerce System (Java OOP)

An object-oriented e-commerce application developed in Java with a **Java Swing** graphical user interface (GUI). This project demonstrates core Object-Oriented Programming (OOP) principles, encapsulation, stock management, and order processing workflows.

## Features

- **User Management (`User`):** Handles customer account details and interactions.
- **Payment Handling (`CreditCard`):** Manages payment information and validation rules.
- **Product & Stock Control (`Product`):** Tracks product details and enforces stock availability checks before purchases.
- **Order Processing (`Order`):** Connects users, products, and payment methods to manage order lifecycles.
- **Graphical User Interface (`EcommerceGUI`):** Built with Java Swing for an interactive desktop experience.
- **Console / Test Runner (`Test`):** Includes a test class to verify core OOP logic and workflows.

## Built With

- **Java** (JDK)
- **Java Swing** (GUI)
- **Apache NetBeans IDE**

## Project Structure

```text
src/
└── e-commerce/
    ├── CreditCard.java
    ├── EcommerceGUI.java
    ├── Order.java
    ├── Product.java
    ├── Test.java
    └── User.java
```
## How to Run

1. Clone this repository:
   `git clone https://github.com/HavvanurAltuntas/ecommerce-java-oop.git`
3. Open **Apache NetBeans IDE**.
4. Go to **File > Open Project...** and select the cloned `ecommerce-java-oop` folder.
5. Run `EcommerceGUI.java` to launch the desktop interface, or `Test.java` to run the console tests.
