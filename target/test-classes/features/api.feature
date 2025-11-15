Feature: API - Restful Booker

  Scenario: Create booking
    When I create a booking with "John" and "Doe"
    Then the booking response should contain "bookingid"
