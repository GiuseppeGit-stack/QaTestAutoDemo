Feature: Test Broken Links section

  Scenario: Verifica del link rotto
    Given I open the "Broken Links - Images" section in Broken Links test
    When I check the broken link
    Then I should confirm the link is broken
