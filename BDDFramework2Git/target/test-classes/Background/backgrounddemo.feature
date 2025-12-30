Feature: This is background demo

Background: User is logged into saucedemo app
Given User is accessing saucedemo login page
When User enters valid username and password
Then  User Should be able to navigate to home page



Scenario: Test menu items

And Click on breadcrum icon
Then User should be able to see menu items


Scenario: Verify add to cart functionality

And Clicks on add to button 
Then Item should be added to the cart
 