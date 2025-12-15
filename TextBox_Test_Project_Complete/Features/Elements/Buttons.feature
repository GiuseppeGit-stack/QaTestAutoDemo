Feature: Buttons Interaction

  Scenario: Double click the button
    Given I open the "Buttons" section in Buttons test
    When I double click the button
    Then I should see the double click message

  Scenario: Right click the button
    Given I open the "Buttons" section in Buttons test
    When I right click the button
    Then I should see the right click message

  Scenario: Single click the button
    Given I open the "Buttons" section in Buttons test
    When I single click the button
    Then I should see the dynamic click message
