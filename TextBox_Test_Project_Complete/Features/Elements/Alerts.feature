Feature: Test handling JavaScript alerts

  Scenario: Basic alert box
    Given I open the "Alerts" section for Alerts
    When I trigger the alert
    Then An alert should appear and I accept it

  Scenario: Timed alert box
    Given I open the "Alerts" section for Alerts
    When I trigger the timed alert
    Then I wait and accept the alert

  Scenario: Confirmation alert
    Given I open the "Alerts" section for Alerts
    When I trigger the confirmation alert
    Then I dismiss the confirmation alert

  Scenario: Prompt alert
    Given I open the "Alerts" section for Alerts
    When I trigger the prompt alert
    Then I enter "Test" in the prompt and accept
