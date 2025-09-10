package com.magento2.pages;

import com.magento2.core.CommonFunctions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchResultsPage extends CommonFunctions {

    private WebDriver driver;


    // ✅ First product in search results
    @FindBy(xpath = "(//img[contains(@class,'product-image-photo')])[1]")
    private WebElement firstProduct;

    // Constructor
    public SearchResultsPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }

    // ✅ Open the first product
    public void openFirstProduct() {
        waitForClick(firstProduct,3);
        firstProduct.click();
    }
}
