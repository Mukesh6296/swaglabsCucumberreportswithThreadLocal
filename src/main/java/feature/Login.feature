Feature: Login functionality of swaglabs application

Scenario: Login function with valid credentials

Given Launch the browser 
And Load the url
And Enter the username as 'standard_user'
And Enter the password as 'secret_sauce'
When Click on Login button
Then It should be logged in
And close the browser

Scenario: Login with invalid credentials
Given Launch the browser 
And Load the url
And Enter the username as 'std'
And Enter the password as 'sec'
When Click on Login button
But It should error message
And close the browser