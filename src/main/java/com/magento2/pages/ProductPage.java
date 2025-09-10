package com.magento2.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {
    private WebDriver driver;
    private By addToCart = By.id("product-addtocart-button");

    public ProductPage(WebDriver driver) { this.driver = driver; }

    public void addToCart() {
        driver.findElement(addToCart).click();
    }
}
