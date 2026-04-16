Feature: add product to cart

 # Background:
  #  Given load the browser
  #  And load the url "https://www.saucedemo.com/"
  # When enter username "standard_user" and password "secret_sauce"
  # And click on login

  Scenario: add single product
    When inventory is displayed click on product "Sauce Labs Backpack"
    And click on add-to-cart button
    Then validate the product name "Sauce Labs Backpack" in cart

 # Scenario Outline: Scenario:add multiple product
   # When inventory is displayed click on product "<Product Name>"
   # And click on add-to-cart button
    #Then validate the product name "<Product Name>" in cart

  #  Examples:
  #    | Product Name             |
  #   | Sauce Labs Bike Light    |
  #  | Sauce Labs Bolt T-Shirt  |
  #  | Sauce Labs Fleece Jacket |
