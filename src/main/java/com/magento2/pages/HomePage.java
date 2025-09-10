package com.magento2.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    private WebDriver driver;
    private By accountMenu = By.cssSelector("a[href*='customer/account/']");
    private By signInLink = By.cssSelector("a[href*='customer/account/login']");
    private By searchInput = By.id("search");
    private By searchButton = By.cssSelector("button[title='Search']");

    public HomePage(WebDriver driver) { this.driver = driver; }

    public void open(String url) { driver.get(url); }

    public void goToLogin() {
        driver.findElement(signInLink).click();
    }

    public void search(String text) {
        driver.findElement(searchInput).clear();
        driver.findElement(searchInput).sendKeys(text);
        driver.findElement(searchButton).click();
    }
}
