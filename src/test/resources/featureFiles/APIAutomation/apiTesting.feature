Feature: API Testing Automation with RestAssured

  @sanity
  Scenario: Verify GET request for user details
    Given I have the API endpoint "/users/2"
    When I send a GET request
    Then the response status code should be 200
    And the response body should contain "Janet" as the first name

  @sanity
  Scenario: Verify POST request to create a new user
    Given I have the API endpoint "/users"
    And the request body is loaded from "createUser.json"
    When I send a POST request
    Then the response status code should be 201
    And the response body should contain "morpheus"

