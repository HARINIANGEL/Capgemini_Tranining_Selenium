Feature:Product to cart
Background:
#Given load the webbrowser
And enter the url "https://www.flipkart.com/"
When Homepage is displayed Search for "iphone"

Scenario:add single product

And click on the product "Apple iPhone 16 (Black, 128 GB)"
When inventry page is displayed click on add to cart
And inventry page is displayed print the price

Scenario Outline:Scenario:add multiple product

And click on the product "<Product Name>"
When inventry page is displayed click on add to cart
And inventry page is displayed print the price

Examples:
|Product Name|
|Apple iPhone 16 Pro Max (Natural Titanium, 256 GB)|
|Apple iPhone 16 (Teal, 128 GB)|
|Apple iPhone 17 (Black, 256 GB)|
