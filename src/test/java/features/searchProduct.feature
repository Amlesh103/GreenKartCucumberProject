Feature: Search and place the order for products

  Scenario: Search experience for product search in both homepage and offers page
    Given User is on GreenCart landing page
    When User searched with short name Tom and extracted actual name of product
    Then User searched with same shortname in offers page to check if product exists
