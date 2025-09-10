package com.magento2.pages;

import com.magento2.core.CommonFunctions;
import com.aventstack.extentreports.ExtentTest;
import dev.failsafe.internal.util.Assert;
import org.apache.http.util.Asserts;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class LoginPage extends CommonFunctions {
    private WebDriver driver;
    private ExtentTest test;

    @FindBy(id = "email")
    private WebElement email;

    @FindBy(id = "pass")
    private WebElement password;

    @FindBy(id = "send2")
    private WebElement signIn;

    @FindBy(xpath = "(//button[@class='action switch'])[1]")
    private WebElement accountSwitch;

    @FindBy(xpath = "(//a[contains(text(),\"Sign Out\")])[1]")
    private WebElement signOut;

    @FindBy(xpath = "//span[@data-ui-id=\"page-title-wrapper\"]")
    private WebElement youAreSignedOutText;

    @FindBy(xpath = "//div[@data-ui-id=\"message-error\"]")
    private WebElement messageerrorText;


    public LoginPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        this.test = test;
        PageFactory.initElements(driver, this);
    }

    public void login(String user, String pass) {
        email.sendKeys(user);
        password.sendKeys(pass);
        signIn.click();
    }

    public void logout() {
        threadWait(3000);
        accountSwitch.click();
        waitForClick(signOut, 10).click();
        Assert.isTrue(youAreSignedOutText.isDisplayed(), "Logout failed" );

    }

    public void Loginfailed() {
        threadWait(3000);
        Assert.isTrue(messageerrorText.isDisplayed(), "Error message not displayed" );
    }
}
