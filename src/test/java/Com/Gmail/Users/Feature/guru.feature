Feature: Store login

This feature deals with the login functionality
@Tc1
Scenario: Login with correct username and correct password

	Given I navigates into loginpage
	When I enteres into "Mercury" and "1234"
	And I entering the singin button
	Then Its navigates to the homepage
	
	@Tc2
	Scenario: Login with correct username and wrong password

	Given I navigates into loginpage
	When I enteres into "Mercury"
	But If wrong password "hi"
	And I entering the singin button
	Then Its shows error msg
	
	
	
