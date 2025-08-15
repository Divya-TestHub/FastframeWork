Feature: Swiggy Food Ordering

  Scenario: Search and order food on Swiggy
    Given I open the Swiggy application
    And I enter the delivery location as "Hyderabad"
    When I search for "Biryani"
    And I select the restaurant "Paradise"
    And I add "Chicken Biryani" to the cart
    And I proceed to checkout
    Then I should see the payment page