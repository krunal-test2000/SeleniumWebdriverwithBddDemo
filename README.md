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
MagentoSeleniumBDDProject/
│── pom.xml                     # Maven dependencies & plugins
│── README.md                   # Project documentation
│
├── src
│   ├── main
│   │   └── java
│   │        └── com.magento2.core      # Core classes (BaseTest, DriverFactory, ConfigReader, Utils)
│   │
│   └── test
│       ├── java
│       │    └── com.magento2
│       │         ├── hooks             # Hooks (Before/After, Screenshot capture)
│       │         ├── pages             # Page Objects (LoginPage, HomePage, CartPage, etc.)
│       │         ├── runners           # TestRunners (Cucumber test runner classes)
│       │         └── stepdefinitions   # Step Definitions for Cucumber
│       │
│       └── resources
│            ├── features               # Cucumber Feature files (.feature)
│            │    ├── Registration.feature
│            │    ├── Login.feature
│            │    ├── ProductSearch.feature
│            │    ├── GuestCheckout.feature
│            │    └── InvalidLogin.feature
│            │
│            ├── config                 # Config files (config.properties, log4j2.xml, etc.)
│            └── allure-results         # Stores raw Allure result files
│
├── drivers                           # (Optional) If WebDriverManager is not used
│    ├── chromedriver.exe
│    └── geckodriver.exe
│
├── target                            # Auto-generated after build
│    ├── allure-results               # Raw results for Allure
│    ├── allure-report                # HTML report after `mvn allure:report`
│    └── test-classes
│
├── reports                           # Store custom reports (Extent, HTML, logs)
     └── screenshots                  # Screenshots for failed test cases
```

📝 Notes

✅ Tests run on Chrome by default via WebDriverManager

⚙️ You can manage the browser type in config.properties file:

browser=chrome   # options: chrome | firefox | edge
baseUrl=https://your-magento-site.com
