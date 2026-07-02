@tag
Feature: Purchase order from Ecommerce Website
 I want to use this template for my feature file
 
 Background:
	Given I landed on Ecommerce Page
 
 @Regression
 Scenario Outline: Positive Test of submitting the order
 	Given Logged in with username <name> and password <password>
 	When I add product <productName> to Cart
 	And Checkout <productName> and submit the Order
 	Then "THANKYOU FOR THE ORDER." message is displayed on ConfirmationPage
 	
 	Examples:
	|name				| password		| productName|
	|Padmaja@test.com	| Yekshith@2016	| ZARA COAT 3|

