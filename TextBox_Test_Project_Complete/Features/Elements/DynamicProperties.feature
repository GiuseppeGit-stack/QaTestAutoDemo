Feature: Test Dynamic Properties section

  Scenario: Verificare il bottone Enable After
    Given I open the "Dynamic Properties" section for Dynamic Properties
    Then The Enable After button should become clickable

  Scenario: Verificare la visibilità del bottone
    Given I open the "Dynamic Properties" section for Dynamic Properties
    Then The Visible After button should become visible

  Scenario: Verificare il cambio colore del bottone
    Given I open the "Dynamic Properties" section for Dynamic Properties
    Then The Color Change button should have a different color
