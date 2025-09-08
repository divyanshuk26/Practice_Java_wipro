Feature: Amazon Login Feature
To test login functionality of Amazon from homepage
Scenario: Valid Login on Amazon
    Given User is on Amazon homepage
    When User navigates to login page
    And User enters email and password
    And Clicks on login button
    Then Amazon home page should be displayed
