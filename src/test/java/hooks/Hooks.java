package hooks;

import context.TestContext;
import driver.DriverFactory;
import config.ConfigManager;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import utils.ScreenshotUtil;

public class Hooks {

    private TestContext context;

    public Hooks(TestContext context) {
        this.context = context;
    }

    @Before
    public void setup() {

        // Initialize Driver
        DriverFactory.initDriver(ConfigManager.get("browser"));

        // Set Driver in Context
        context.setDriver(DriverFactory.getDriver());

        // Launch Application
        context.getDriver().get(ConfigManager.get("baseUrl"));
    }

    @After
    public void tearDown(Scenario scenario) {

        if (scenario.isFailed()) {

            byte[] screenshot = ScreenshotUtil.takeScreenshot(context.getDriver());

            scenario.attach(screenshot, "image/png", "Failure Screenshot");
        }

        DriverFactory.quit();
    }
}