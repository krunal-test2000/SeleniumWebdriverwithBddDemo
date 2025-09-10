package com.magento2.steps;

import io.cucumber.java.en.*;
import io.restassured.response.Response;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ApiSteps {

    private String endpoint;
    private String requestBody;
    private Response response;
    private final String baseUrl = "https://reqres.in/api";

    @Given("I have the API endpoint {string}")
    public void setApiEndpoint(String endpointPath) {
        endpoint = baseUrl + endpointPath;
    }

    @Given("the request body is loaded from {string}")
    public void setRequestBodyFromFile(String fileName) throws IOException {
        String filePath = "src/test/resources/testdata/" + fileName;
        requestBody = new String(Files.readAllBytes(Paths.get(filePath)));
    }

    @When("I send a GET request")
    public void sendGetRequest() {
        response = given()
                .header("Content-Type", "application/json")
                .when()
                .get(endpoint);
    }

    @When("I send a POST request")
    public void sendPostRequest() {
        response = given()
                .header("Content-Type", "application/json")
                .body(requestBody)
                .when()
                .post(endpoint);
    }

    @Then("the response status code should be {int}")
    public void verifyStatusCode(int statusCode) {
        response.then().statusCode(statusCode);
    }

    @Then("the response body should contain {string} as the first name")
    public void verifyFirstName(String firstName) {
        response.then().body("data.first_name", equalTo(firstName));
    }

    @Then("the response body should contain {string}")
    public void verifyBodyContains(String expectedValue) {
        response.then().body("name", equalTo(expectedValue));
    }
}
