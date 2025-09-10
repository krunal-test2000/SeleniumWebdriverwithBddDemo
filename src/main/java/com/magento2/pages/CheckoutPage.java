package com.magento2.pages;

import com.github.javafaker.Faker;
import com.magento2.core.CommonFunctions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage extends CommonFunctions {

    private WebDriver driver;
    private Faker faker;

    public CheckoutPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        this.faker = new Faker(); // initialize Faker
        PageFactory.initElements(driver, this);
    }

    // Customer basic details
    @FindBy(id = "customer-email")
    public WebElement emailAddress;

    @FindBy(name = "firstname")
    public WebElement firstName;

    @FindBy(name = "lastname")
    public WebElement lastName;

    @FindBy(name = "company")
    public WebElement company;

    @FindBy(name = "street[0]")
    public WebElement streetAddress1;

    @FindBy(name = "street[1]")
    public WebElement streetAddress2;

    @FindBy(name = "country_id")
    public WebElement country;

    @FindBy(name = "region_id")
    public WebElement state;

    @FindBy(name = "city")
    public WebElement city;

    @FindBy(name = "postcode")
    public WebElement zipCode;

    @FindBy(name = "telephone")
    public WebElement phoneNumber;

    // Shipping method
    @FindBy(xpath = "//input[@value='freeshipping_freeshipping']")
    public WebElement freeShippingOption;

    @FindBy(xpath = "//button[@data-role='opc-continue']")
    public WebElement continueButton;

    @FindBy(xpath = "//div[@aria-label='Close']")
    public WebElement closeButton;

    @FindBy(xpath = "//button[@title='Place Order']")
    public WebElement PlaceOrderButton;


    // Fill basic customer details with Faker
    public void enterBasicCustomerDetails() {
        String email = faker.internet().emailAddress();
        String fName = faker.name().firstName();
        String lName = faker.name().lastName();
        String comp = faker.company().name();
        String street1 = faker.address().streetAddress();
        String street2 = faker.address().secondaryAddress();
        String countryName = "United States"; // keeping static
        String stateName = "Alabama"; // keeping static
        String cityName = faker.address().city();
        String zip = faker.address().zipCode();
        String phone = faker.phoneNumber().cellPhone();

        emailAddress.sendKeys(email);
        firstName.sendKeys(fName);
        lastName.sendKeys(lName);
        company.sendKeys(comp);
        streetAddress1.sendKeys(street1);
        streetAddress2.sendKeys(street2);
        country.sendKeys(countryName);
        state.sendKeys(stateName);
        city.sendKeys(cityName);
        scrollToElement(zipCode);


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.cssSelector("iframe[data-test-id='interactive-frame']")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@aria-label='Close']")));
        threadWait(6000);
        waitForClick(closeButton,3000);
        closeButton.click();

        driver.switchTo().defaultContent();
       zipCode.sendKeys(zip);
        phoneNumber.sendKeys(phone);

    }

    // Select shipping method and continue
    public void selectShippingAndContinue() {
        freeShippingOption.click();
        continueButton.click();
        waitForClick(PlaceOrderButton,20);
        threadWait(3000);
        PlaceOrderButton.click();
    }
}
