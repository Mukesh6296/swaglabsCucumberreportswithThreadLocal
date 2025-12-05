Feature: E2E Order Completion

Scenario: E2E Verify the Order Completion
Given Launch the browser 
And Load the url
And Enter the username as 'standard_user'
And Enter the password as 'secret_sauce'
When Click on Login button
Then It should be logged in
And  Add the first three items 
Then Verify in the cart shows 3 items added
Then Click on Cart button 
Then Navigate to the cart page
And click on the checkout button
And  Verify that user is in checkoutPage 
Then Enter Firstname 
And  Enter SecondName	
And  Enter Postal Code
Then Click continue button takes back to checkout overview page
Then Verify that payment Information is genrated automatically 
Then  Check  Shipping information is available 
Then  verify Price total is available 
And   click Finish
Then verify landed on order completion page 
And verify order completed message is displayed 
And  verify the dispatch details are displayed 
Then  click on back to home takes back to inventory page 
And close the browser

