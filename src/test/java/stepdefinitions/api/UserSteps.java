package stepdefinitions.api;

import context.TestContext;
import api.client.UserApiClient;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

public class UserSteps {

    private TestContext context;

    public UserSteps(TestContext context) {
        this.context = context;
    }

    @When("user calls get user api")
    public void callApi() {
        Response res = UserApiClient.getUser();
        context.setResponse(res);
    }
}