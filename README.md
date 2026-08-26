# DemoBlaze E-Commerce Automation

A Java-based Selenium WebDriver automation project that automates an end-to-end e-commerce workflow on the DemoBlaze application using **TestNG, Maven, and Page Object Model (POM)**.

## Technologies Used

* Java
* Selenium WebDriver
* TestNG
* Maven
* Apache POI
* Page Object Model (POM)
* Git & GitHub

## Automation Scenarios

The project automates the following flow:

**Sign Up → Login → Random Product Selection → Product Validation → Add to Cart → Checkout → Order Confirmation**

### Key Validations

* Login functionality
* Random product selection
* Product name validation
* Add to cart
* Checkout process
* Successful order confirmation

## Framework Structure

The project follows the **Page Object Model (POM)** design pattern.

* **Page Objects** – Contains locators and page-specific actions.
* **Utility Classes** – Handles WebDriver setup, Excel data, properties, and random product selection.
* **Test Class** – Contains the end-to-end test execution.

## Project Structure

```text
DemoBlaze_ECommerce_Automation
│
├── src
│   ├── main
│   │   ├── java
│   │   │   ├── objRepo
│   │   │   │   ├── StoreSignupPage.java
│   │   │   │   ├── StoreLoginPage.java
│   │   │   │   ├── StoreHomeProdPage.java
│   │   │   │   ├── StoreProdPage.java
│   │   │   │   ├── StoreAddToCartPage.java
│   │   │   │   ├── StorePlaceOrderPage.java
│   │   │   │   └── StoreGetConfirmationPage.java
│   │   │   │
│   │   │   └── utility
│   │   │       ├── BaseClass.java
│   │   │       ├── ExcelUtil.java
│   │   │       ├── JavaUtil.java
│   │   │       └── PropUtil.java
│   │   │
│   │   └── resources
│   │       └── project.properties
│   │
│   └── test
│       └── java
│           └── testScripts
│               └── AssignmentTest.java
│
├── .gitignore
├── pom.xml
```


## How to Run

### Prerequisites

* Java JDK
* Maven
* Chrome Browser
* Eclipse  

Run the test using:

```bash
mvn test
```

Or run `AssignmentTest.java` as a **TestNG Test** from Eclipse.


## Author

**Vedhadivya L**
