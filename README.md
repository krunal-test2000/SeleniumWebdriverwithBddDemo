# 🛒 Magento Selenium BDD Project (POM + Cucumber + Reports )

This project demonstrates **automation testing** of a Magento application using:  
- **Page Object Model (POM)**  
- **Cucumber BDD**  
- **Allure/extends Reports**  
- **Selenium WebDriver with WebDriverManager**  

It includes **real-world eCommerce test flows** like user login, product search, full order placing, checkout flow and dummyy GET / POST API flows . 🚀  

---

## 📦 What’s Included

✅ **Java + Selenium WebDriver (POM)**  
✅ **Cucumber BDD** with `.feature` files  
✅ **Allure reporting** (`allure-cucumber6-jvm`)  
✅ **WebDriverManager** (no need to manually manage browser drivers)  
✅ **Feature Scenarios**:
1. 👤 User Registration  
2. 🔑 User Login  
3. 🛍 Product Search & Add to Cart  
4. 💳 Guest Checkout  
5. ❌ Invalid Login (Negative Test)  

---

## 🛠 Prerequisites

- ☕ Java **11+**  
- 🐘 Apache Maven   

---

## ▶️ How to Run Tests

1. **Clone the repository**  
   ```bash
   git clone https://github.com/krunal-test2000/SeleniumWebdriverwithBddDemo.git
   cd SeleniumWebdriverwithBddDemo
   mvn clean test
   mvn allure:report
   mvn allure:serve
  
📂 Project Structure
```
SeleniumWebdriverM2/
├─ .idea/                               # IntelliJ project files
├─ allure-results/                      # Allure report raw data
├─ src/
│  ├─ main/
│  │  └─ java/
│  │     └─ com.magento2/
│  │        ├─ core/                    # Core utilities & base classes
│  │        │  ├─ BaseTest.java
│  │        │  ├─ CommonFunctions.java
│  │        │  ├─ ConfigReader.java
│  │        │  ├─ DriverManager.java
│  │        │  └─ ExtentReportManager.java
│  │        └─ pages/                   # Page Object Model classes
│  │           ├─ CartPage.java
│  │           ├─ CheckoutPage.java
│  │           ├─ HomePage.java
│  │           ├─ LoginPage.java
│  │           ├─ ProductPage.java
│  │           └─ SearchResultsPage.java
│  └─ test/
│     ├─ java/
│     │  └─ com.magento2/
│     │     ├─ hooks/
│     │     │  └─ ReportHooks.java
│     │     ├─ runner/
│     │     │  └─ TestRunner.java
│     │     └─ steps/
│     │        ├─ ApiSteps.java
│     │        └─ OrderPlacingSteps.java
│     └─ resources/
│        ├─ config.properties           # Project configuration file
│        ├─ featureFiles/               # Cucumber feature files
│        │  └─ APIAutomation/
│        └─ FailedTCScreenshots/       # Failed test case screenshots
├─ Reports/
│  └─ ExtentReport.html                 # Extent report HTML
└─ pom.xml                               # Maven project file


```

📝 Notes

config.properties is placed under src/test/resources/ for test configurations.

Feature files are under src/test/resources/featureFiles/.

Screenshot and report folders are outside java/ for better separation.

⚙️ You can manage the browser type in config.properties file:

browser=chrome   # options: chrome | firefox | edge
baseUrl=https://your-magento-site.com
