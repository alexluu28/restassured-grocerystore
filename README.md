# 🛒 Grocery Store API Automation Framework

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![RestAssured](https://img.shields.io/badge/Rest_Assured-02569B?style=for-the-badge&logo=java&logoColor=white)
![TestNG](https://img.shields.io/badge/TestNG-FF7F00?style=for-the-badge&logo=testng&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

## 📄 Project Overview
This is a robust **API Automation Framework** built using **Java** and **RestAssured**. It automates the End-to-End (E2E) purchase flow for the [Simple Grocery Store API](https://simple-grocery-store-api.glitch.me).

Unlike simple "mock" tests, this framework handles **stateful transactions**, requiring dynamic authentication, cart management, and order verification.

### 🎯 Key Features
* **Architecture:** Modular design separating Tests, Endpoints (Routes), and Data Models (POJOs).
* **Dynamic Auth:** Automatically registers a new API Client to generate a fresh `Bearer Token` for every test run.
* **Data Management:** Uses **Lombok** for clean Data Models and **JavaFaker** for generating unique customer data.
* **Reporting:** Integrated with TestNG for execution control and assertion management.
* **CI/CD Ready:** Maven-based project structure suitable for Jenkins or GitHub Actions pipelines.

---

## 🛠️ Tech Stack
* **Language:** Java 11
* **Library:** RestAssured (v5.3.x)
* **Test Runner:** TestNG (v7.x)
* **Build Tool:** Maven
* **Utilities:**
    * *Jackson Databind* (JSON Serialization/Deserialization)
    * *Lombok* (Boilerplate reduction)
    * *JavaFaker* (Test Data Generation)

---

## 📂 Project Structure

```text
src/test/java
+-- com.ecommerce.api
    +-- config           // ConfigManager (Reads Environment URLs)
    +-- models           // POJOs (AuthRequest, CartItem, OrderRequest)
    +-- routes           // API Endpoints (Auth, Cart, Order)
    +-- tests            // Test Classes (E2E Execution)

src/test/resources
+-- config.properties    // Base URL configuration