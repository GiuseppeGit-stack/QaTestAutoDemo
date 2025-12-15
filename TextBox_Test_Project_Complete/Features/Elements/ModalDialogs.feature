Feature: Modal Dialogs

  Scenario: Open and validate small and large modal dialogs
    Given I open the "Modal Dialogs" page from main menu
    When I click the Small Modal button
    Then I should see the small modal and close it
    When I click the Large Modal button
    Then I should see the large modal and close it

