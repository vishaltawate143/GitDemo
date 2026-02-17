@tag
Feature: Purchase the  order from e-commerce website 

Background:
Given landed on ecommerce page

@Regression
Scenario Outline: Positive test of purchasing the order
Given logedin  with username<Name> and password <Password>
When  i added product <productName> to cart
And checkout <productName> and submit the order
Then "THANKYOU FOR THE ORDER." Message is display on Confirmationpage


Examples:
|Name 					  |Password|productName|
|vishaltawate143@gmail.com|Vishal@123|ZARA COAT 3|