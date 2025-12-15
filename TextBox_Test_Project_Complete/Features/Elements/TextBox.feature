Feature: Elements > Text Box

  Scenario: Compilare modulo Text Box e verificare output
    Given I navigate to "Text Box" from Home
    When I enter Full Name "Mario Rossi", Email "mario@example.com", Address "Via Roma 1"
    Then I should see the name and email in the output
