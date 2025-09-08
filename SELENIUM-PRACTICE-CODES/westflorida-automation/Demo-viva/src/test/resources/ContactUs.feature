Feature: Contact Us Page validation
	Scenario : Verify ContactUs page
		Given I am ont he Contact us page
		Then the page title should be "Contact Us"
		And the phone number should be displayed 
		And the address should be displayed 
		And the email should be displayed
		