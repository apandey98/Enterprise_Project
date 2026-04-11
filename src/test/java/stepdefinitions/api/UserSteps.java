package stepdefinitions.api;

import api.endpoints.UserApi;
import io.cucumber.java.en.*;
import io.restassured.response.Response;
import org.testng.Assert;

public class UserSteps {

    UserApi userAPI = new UserApi();
    Response response;

    @When("user hits get user API")
    public void getUser() {
        response = userAPI.getUserById(1);
    }

    @Then("status code should be {int}")
    public void validateStatus(int code) {
        Assert.assertEquals(response.getStatusCode(), code);
    }
}