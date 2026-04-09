package stepdefinitions.ui;

import context.TestContext;
import pages.LoginPage;
import io.cucumber.java.en.When;

public class LoginSteps {

    private TestContext context;
    private LoginPage loginPage;

    public LoginSteps(TestContext context) {
        this.context = context;
        this.loginPage = new LoginPage(context.getDriver());
    }

    @When("user logs in")
    public void userLogsIn() {
        loginPage.login("admin", "admin");
    }
}