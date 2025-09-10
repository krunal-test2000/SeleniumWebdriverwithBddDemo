package com.magento2.pages;

import com.magento2.core.CommonFunctions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage extends CommonFunctions {

    private WebDriver driver;

    // Mini cart icon
    @FindBy(xpath = "//a[contains(@class,'action showcart')]")
    private WebElement miniCartIcon;

    // View cart link
    @FindBy(xpath = "//a[contains(text(),'shopping cart')]")
    private WebElement viewCartLink;

    // Proceed to checkout button
    @FindBy(xpath = "//button[@data-role='proceed-to-checkout' and @title='Proceed to Checkout']")
    private WebElement proceedToCheckoutBtn;

    @FindBy(xpath = "//input[@title=\"Qty\"]")
    private WebElement Qtyinput;

    @FindBy(xpath = " //button[@value=\"update_qty\"]")
    private WebElement update_qtyBtn;

    @FindBy(xpath = " //td[@data-th=\"Order Total\"]")
    private WebElement OrderTotal_text;

    @FindBy(xpath = " //td[@class='col price']//span[@class='cart-price']//span[@class='price']")
    private WebElement ProductPrice_text;


    // Constructor
    public CartPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Actions
    public void openMiniCart() {
        miniCartIcon.click();
    }

    public void clickViewCart() {
        waitForClick(viewCartLink, 5);
        viewCartLink.click();
    }

    public void clickProceedToCheckout() {
        proceedToCheckoutBtn.click();
    }

    // Combined flow
    public void goToCheckout() {
        openMiniCart();
        clickViewCart();
        clickProceedToCheckout();
    }
    int qty=0;
    public void addTheQuantity(int qty) {
        clickViewCart();
        waitForClick(Qtyinput, 3000);
        Qtyinput.clear();
        threadWait(2000);
        Qtyinput.sendKeys(String.valueOf(qty));
        this.qty=qty;
        threadWait(2000);
        update_qtyBtn.click();
        threadWait(3000);
    }

    public void checkTotalAmount() {
        String totalText = OrderTotal_text.getText().replace("$", "").trim();
        double total = Double.parseDouble(totalText);

        String priceText = ProductPrice_text.getText().replace("$", "").trim();
        double price = Double.parseDouble(priceText);

        double expectedTotal = price * qty;

        if (total == expectedTotal) {
            System.out.println("✅ Total amount is correct: " + total);
        } else {
            System.out.println("❌ Total amount is wrong. Expected: " + expectedTotal + " but found: " + total);
        }
    }
}