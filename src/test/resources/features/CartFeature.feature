Feature: Search and add items to cart

  
  Scenario Outline:Validate product dsfearch and offer comparison
    When User Lands on Greenkart Application
    When User Search for <VegName> in product page and retrieve the Product name
    Then User add the item to cart
    And Validate the presence of button

    Examples:
      | VegName |
      | Tom     |
