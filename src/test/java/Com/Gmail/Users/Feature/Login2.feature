Feature: Store login

This feature deals with the login functionality.
Scenario: Login with correct username and correct password

Given I navigates to login page
#And I entered username and password
When I enter "admin1" and "password"
And I click signin button
Then Its navigat to the HomePage
