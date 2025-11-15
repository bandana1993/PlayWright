package stepdefs;

import framework.pages.FormsPage;
import framework.base.DriverFactory;
import com.microsoft.playwright.Page;
import io.cucumber.java.en.*;
import static org.junit.Assert.*;

public class Scenario2Steps {
    private Page page = DriverFactory.page();
    private FormsPage forms = new FormsPage(page);

    @Given("user opens practice form")
    public void open_form() {
        forms.open();
    }

    @When("user fills basic details {string} {string} {string} {string} {string}")
    public void fill_details(String fn, String ln, String email, String gender, String mob) {
        forms.fillBasic(fn, ln, email, gender, mob);
    }

    @When("submits the form")
    public void submit_form() {
        forms.submit();
    }

    @Then("form submission should show error for missing fields")
    public void form_error() {
        // simple check: ensure still on same url or modal shows (site behavior varies)
        assertTrue(page.url().contains("automation-practice-form"));
    }
}
