Feature: UI automation suite for magento 2 Checkout flow

Feature: Magento Guest Checkout

  @sanity @Regression
  Scenario: verify Guest user adds product and proceeds to checkout
    Given I open the Magento demo site
    When I search for "bag"
    And I open first product result
    And I add product to cart
    And I proceed to checkout with Fill in customer details
    Then I should be on the checkout page

  @sanity
  Scenario: verify Login with valid credentials
    Given I open the Magento demo site
    When I go to login page
    And I login with credentials "reffufroupeufa-3635@yopmail.com" and "i7KA#u7YRq3.7FP"
    Then I have logout from the account

  @sanity
  Scenario: verify Login with invalid credentials
    Given I open the Magento demo site
    When I go to login page
    And I login with credentials "test@example.com" and "password"
    Then I should get an error message

  @sanity
 Scenario: verify correct Order Total is displayed in the cart after adding the product quantity
    Given I open the Magento demo site
    When I search for "bag"
    And I open first product result
    And I add product to cart
    And I update product quantity to 3 in the cart
    Then I should see correct order total in the cart

