@google
Feature: Google Search and Navigate

  Scenario: Search testing and open first result
    Given I open Google
    When I search for "testing"
    #And I click the first search result
    #Then I should navigate to the result page
