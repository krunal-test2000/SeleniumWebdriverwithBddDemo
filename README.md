Magento Selenium BDD Project (POM + Cucumber + Allure)
=======================================================

What is included:
- Java + Selenium WebDriver (POM)
- Cucumber BDD (.feature files)
- Allure integration (allure-cucumber6-jvm)
- WebDriverManager for driver binaries
- 4 feature scenarios:
  1) User Registration
  2) User Login
  3) Product Search & Add to Cart
  4) Guest Checkout
  5) Invalid Login (negative)

How to run:
1. Ensure Java 11+ and Maven are installed.
2. Run tests:
   mvn clean test
3. Generate Allure report:
   mvn allure:report
   mvn allure:serve

Notes:
- Tests use ChromeDriver by WebDriverManager. Chrome must be installed.
- Update waits and locators as needed for your environment.
