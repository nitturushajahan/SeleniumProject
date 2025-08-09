Feature: CRM login page


Scenario: user Login on CRM Homepage
Given user Launch the Home page
Then user enter the "<username>" and "<lastname>" 
And submit the form page
Then verify the homepage title
