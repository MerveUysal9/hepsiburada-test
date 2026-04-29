# Hepsiburada E2E Test Automation Project

This repository contains the automated test suite for the **VENHANCER AUTOMATION ASSIGNMENT**. The project is designed using the **Page Object Model (POM)** pattern to ensure maintainability, scalability, and code quality.

## 🚀 Project Overview
The automation covers the following end-to-end user journey on [Hepsiburada](https://www.hepsiburada.com):
1.  **Navigate** to the homepage.
2.  **Search** for a product (e.g., "laptop").
3.  **Verify** that search results are displayed.
4.  **Apply** at least one filter (e.g., Brand or Price Range).
5.  **Verify** that results are updated after filtering.
6.  **Select** a product from the list and switch to the new tab.
7.  **Verify** that the Product Detail Page (PDP) is opened.
8.  **Add** the product to the cart.
9.  **Navigate** to the cart page.
10. **Verify** that the selected product is present in the cart.

---

## 🛠 Tech Stack
* **Java 11**: Core programming language.
* **Selenium WebDriver (4.18.1)**: Browser automation library.
* **TestNG**: Test execution, lifecycle management, and assertions.
* **Maven**: Build and dependency management.
* **WebDriverManager**: Automated management of binary drivers (ChromeDriver).
* **VS Code**: Primary development environment.

---

## 🏗 Framework Architecture (POM)
The project is structured into two main layers to separate UI logic from test execution:

* **`src/main/java/pages/`**: Contains Page Objects.
    * `BasePage.java`: Common driver initializations and reusable explicit wait methods.
    * `HomePage.java`: Search box interactions and cookie handling.
    * `ProductListPage.java`: Filtering logic and result verification.
    * `ProductDetailPage.java`: Tab management and add-to-cart actions.
    * `CartPage.java`: Final verification of the product in the shopping cart.

* **`src/test/java/tests/`**: Contains the test suite.
    * `HepsiburadaTest.java`: Defines the end-to-end test flow and assertions.

---

## ⚙️ How to Run
### Prerequisites
* Java JDK 11 or higher.
* Maven installed and configured.
* Google Chrome browser.

### Execution
1. **Clone the project:**
   ```bash
   git clone [https://github.com/MerveUysal9/hepsiburada-test-automation.git](https://github.com/MerveUysal9/hepsiburada-test-automation.git)
   cd hepsiburada-test-automation