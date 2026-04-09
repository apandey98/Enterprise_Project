package stepdefinitions.common;

import context.TestContext;
import io.cucumber.java.en.Then;
import org.testng.Assert;

public class CommonSteps {

    private TestContext context;

    public CommonSteps(TestContext context) {
        this.context = context;
    }

    @Then("status code should be {int}")
    public void validateStatus(int code) {
        Assert.assertEquals(context.getResponse().getStatusCode(), code);
    }
}