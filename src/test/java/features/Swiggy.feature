Feature: Swiggy Food Ordering
@Swiggy
  Scenario: Search and order food on Swiggy
    Given user open the Browser
    And User open the "URL" application
   # When user click on the dropdown menu
  #  And user enter the delivery location as "Hyderabad"
    When user search for "Paradise Biryani"
    And user search the "Chicken Biryani" on menu
    When user add to the cart
    And I proceed to checkout
    Then I should see the payment page