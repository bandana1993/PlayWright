Feature: Scenario 1 - Registration, Login and Book Search

  Scenario: Register, login and search a book
    Given user is on registration page
    When user registers with "Test" "User" "testuser123" "Password@123"
    Given user is on login page
    When user logs in with "testuser123" and "Password@123"
    When user searches for book "Git Pocket Guide"
    Then book "Git Pocket Guide" should be present
