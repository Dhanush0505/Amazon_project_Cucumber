Feature: Deal of the day

@tag1
  Scenario: Navigate to deals and open deal of the day
    Given launch the url
    Then Assert the title and url of the page
    When Click on the Deals page
    Then Click on the first product
    Then Assert the first product
    And navigate back to deals page
    Then Click on the Second product 
    Then Assert the second product
