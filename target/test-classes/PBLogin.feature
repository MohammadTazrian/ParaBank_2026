@functional
Feature: Parabank login testing
Description: User should already have an account in Parabank 
#Background:
@TC1 @smoke @regression
Scenario Outline: As a user, I want to login to the Parabank site with valid credentials,
so that I can use the bank website
Given Open the browser
And pass the Parabank URL "<URL>"
When Enter the username "<username>"
And Enter the password "<password>"
And click on Login button 
Then validate Login is successful
Given Quit all browser
Examples: 
|URL                                              |username |password    |
|https://parabank.parasoft.com/parabank/index.htm |ahmaaad  |TGJwew66wf3 |
