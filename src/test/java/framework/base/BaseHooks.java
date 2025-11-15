package framework.base;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class BaseHooks {
    @Before
    public void beforeScenario() {
        // default: chromium, headless = false for local debugging
        DriverFactory.initDriver("chromium", true);
    }

    @After
    public void afterScenario() {
        DriverFactory.quitDriver();
    }
}
