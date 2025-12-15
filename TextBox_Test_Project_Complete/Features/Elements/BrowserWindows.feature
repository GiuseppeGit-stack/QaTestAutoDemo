Feature: Test Browser Windows behavior

  Scenario: Aprire una nuova scheda
    Given I open the "Browser Windows" section for Browser Windows
    When I click the New Tab button
    Then A new tab should open

  Scenario: Aprire una nuova finestra
    Given I open the "Browser Windows" section for Browser Windows
    When I click the New Window button
    Then A new window should open
