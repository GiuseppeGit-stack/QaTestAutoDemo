Feature: Check Box

  Scenario: Selezionare la voce "Home" e verificarne l'espansione
    Given I open the "Check Box" section
    When I expand the tree and select the "Home" checkbox
    Then I should see "You have selected : home" in the output