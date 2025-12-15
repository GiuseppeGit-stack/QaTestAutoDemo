Feature: Web Tables Functionality

  Scenario: Aggiunta utente e verifica nella tabella
    Given I open the "Web Tables" section in Web Tables test
    When I add a user with First Name "Luca", Last Name "Verdi", Email "luca.verdi@example.com", Age "35", Salary "50000", Department "IT"
    Then I should see the user "luca.verdi@example.com" in the table
