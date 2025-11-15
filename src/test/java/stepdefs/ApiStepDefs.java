package stepdefs;

import framework.pages.ApiBookingClient;
import io.cucumber.java.en.*;
import static org.junit.Assert.*;
import org.json.JSONObject;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.path.json.JsonPath;
import static org.junit.Assert.assertTrue;

public class ApiStepDefs {

    private String responseBody;

    @When("I create a booking with {string} and {string}")
    public void create_booking(String firstName, String lastName) throws Exception {
        ApiBookingClient client = new ApiBookingClient();
        responseBody = client.createBooking(firstName, lastName);
        System.out.println("Booking Response: " + responseBody);
    }

    @Then("the booking response should contain {string}")
    public void check_response(String expectedKey) {
        System.out.println("Raw Response: " + responseBody);

        JsonPath json = new JsonPath(responseBody);

        // true if bookingid exists
        assertTrue("Expected key not found: " + expectedKey,
                json.get(expectedKey) != null);
    }
}

