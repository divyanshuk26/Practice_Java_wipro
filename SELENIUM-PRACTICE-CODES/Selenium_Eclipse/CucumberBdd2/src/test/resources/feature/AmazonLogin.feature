Feature: Amazon
Scenario: Successful login with valid credentials
Given User is on Amazon login page
When User enters valid username "8668729413" and password "anshudivya"
And clicks on Login button
Then User should be navigated to the account page
And a success message should be displayed