    Feature: To Search with multiple test data

@tag1
Scenario Outline: Searching the products
  Given Launch the url
  When Click on the Search Option
  Then Enter the "<item>" to be searched
  Then Click on the first item
  Then Assert the url and item

Examples:
  | item     |
  | Watches  |
  | Shoes    |
  | Laptop   |
     