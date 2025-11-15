Feature: Scenario 3 - Alerts, Frames and Widgets

  Scenario: Alerts and Frames and Widgets
    Given user opens alerts page
    When user triggers alert
    Given user opens nested frames
    Then inner frame should return some content
    Given user opens widgets datepicker
    When user selects date "10/10/1990"
