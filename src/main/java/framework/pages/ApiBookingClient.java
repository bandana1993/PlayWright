package framework.pages;

import org.json.JSONObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.json.JSONObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.json.JSONObject;

public class ApiBookingClient {
    private final String base = "https://restful-booker.herokuapp.com";

    public String createBooking(String first, String last) throws Exception {
        JSONObject body = new JSONObject()
                .put("firstname", first)
                .put("lastname", last)
                .put("totalprice", 111)
                .put("depositpaid", true)
                .put("bookingdates", new JSONObject()
                        .put("checkin", "2023-01-01")
                        .put("checkout", "2023-01-02"))
                .put("additionalneeds", "Breakfast");

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create(base + "/booking"))
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")   // <-- add this
                .POST(HttpRequest.BodyPublishers.ofString(body.toString()))
                .build();


        HttpResponse<String> resp = client.send(req, HttpResponse.BodyHandlers.ofString());
        System.out.println("Status Code: " + resp.statusCode());
        System.out.println("Response Body: " + resp.body());
        return resp.body();
    }
}
