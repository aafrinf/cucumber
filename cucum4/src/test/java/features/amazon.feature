@sanity
Feature: SauceDemo Login Feature

  Background: 
    Given user is on SauceDemo login page

  Scenario Outline: Verify login functionality
    When user enters username "<username>" and password "<password>"
    And clicks on login button
    Then user should see the products page
    When user add a product to the cart
    Then the cart badge should be updated

    @smoke
    Examples: 
      | username                  | password    |
      | aafriniqbal2002@gmail.com | Aafrin@1325 |
      | zainabbegam042@gmail.com  | Iqbal@1212  |
