Feature: Test demoqa.com Links section

  Scenario: Open simple home link
    Given I open the "Links" section in Links test
    When I click the home link
    Then a new tab should open with the home page
