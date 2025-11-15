package stepdefs;

import framework.pages.BookStorePage;
import framework.pages.LoginPage;
import framework.pages.RegistrationPage;
import framework.base.DriverFactory;
import com.microsoft.playwright.Page;
import io.cucumber.java.en.*;

import static org.junit.Assert.*;

public class Scenario1Steps {
    private Page page = DriverFactory.page();
    private LoginPage loginPage = new LoginPage(page);
    private RegistrationPage regPage = new RegistrationPage(page);
    private BookStorePage bookPage = new BookStorePage(page);

    @Given("user is on registration page")
    public void user_on_registration() {
        regPage.open();
    }

    @When("user registers with {string} {string} {string} {string}")
    public void user_registers(String fn, String ln, String user, String pass) {
        regPage.register(fn, ln, user, pass);
    }

    @Given("user is on login page")
    public void user_on_login() {
        loginPage.open();
    }

    @When("user logs in with {string} and {string}")
    public void user_logs_in(String user, String pass) {
        loginPage.login(user, pass);
    }

    @When("user searches for book {string}")
    public void user_searches_book(String book) {
        bookPage.open();
        bookPage.searchBook(book);
    }

    @Then("book {string} should be present")
    public void book_should_be_present(String book) {
        assertTrue(bookPage.isBookPresent(book));
    }
}
