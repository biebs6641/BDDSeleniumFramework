Feature: Search and Place order for Products



 @smoke
  Scenario Outline: Validate product search and offer comparison
    When User Lands on Greenkart Application
    When User Search for <VegName> in product page and retrieve the Product name
    Then User Searched for same ShortName in offers page to check if product exists

    Examples:
      | VegName |
      | Tom     |
      | Beet    |
      