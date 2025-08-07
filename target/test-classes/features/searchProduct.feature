Feature: Search and place the order for Products

Scenario: Search Experience for product search in both home and offers page

Given User is on GreenCart Landing page
When User searched with Shortname "Tom" and extracted actual naame of product
Then User searched for "Tom" Shortname in offers page
And validate product name in offers page matches with Landing Page