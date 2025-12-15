Feature: Radio Button Functionality

  Scenario: Selezionare l'opzione "Yes" e verificarne il risultato
    Given I open the "Radio Button" section in Radio Button test
    When I select the "Yes" radio option
    Then I should see the selected radio as "Yes"

  Scenario: Selezionare l'opzione "Impressive" e verificarne il risultato
    Given I open the "Radio Button" section in Radio Button test
    When I select the "Impressive" radio option
    Then I should see the selected radio as "Impressive"
