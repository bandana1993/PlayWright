Feature: Scenario 2 - Interact with Forms

  Scenario: Fill and submit practice form
    Given user opens practice form
    When user fills basic details "Bandana" "Nath" "bandana@example.com" "Female" "9876543210"
    When submits the form
    Then form submission should show error for missing fields
