@tag
Feature:ErrorValidation 

@ErrorValidation

Scenario Outline:
Given  I landed on ecommerce page
When logedin  with username<Name> and password <Password>
Then "Incorrect email or password." message is display


Examples:
|Name 					  |Password|
|vishaltawate143@gmail.come|Vishal@123|

