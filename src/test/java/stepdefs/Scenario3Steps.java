package stepdefs;

import framework.pages.AlertsPage;
import framework.pages.FramesPage;
import framework.pages.WidgetsPage;
import framework.base.DriverFactory;
import com.microsoft.playwright.Page;
import io.cucumber.java.en.*;
import static org.junit.Assert.*;

public class Scenario3Steps {
    private Page page = DriverFactory.page();
    private AlertsPage alerts = new AlertsPage(page);
    private FramesPage frames = new FramesPage(page);
    private WidgetsPage widgets = new WidgetsPage(page);

    @Given("user opens alerts page")
    public void open_alerts() {
        alerts.open();
    }

    @When("user triggers alert")
    public void trigger_alert() {
        alerts.clickAlertButton();
    }

    @Given("user opens nested frames")
    public void open_frames() {
        frames.open();
    }

    @Then("inner frame should return some content")
    public void check_frame() {
        String content = frames.getInnerFrameText();
        assertNotNull(content);
    }

    @Given("user opens widgets datepicker")
    public void open_datepicker() {
        widgets.openDatePicker();
    }

    @When("user selects date {string}")
    public void pick_date(String date) {
        widgets.pickDate(date);
    }
}
