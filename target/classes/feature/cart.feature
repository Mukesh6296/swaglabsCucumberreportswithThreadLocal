Feature: cart for modifyiing the items

Scenario: Remove the added items from the cart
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
And Remove the added items from the cart
And close the browser

Scenario: navigate back to inventory page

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
And  scrolldown and go back to continue shopping
And close the browser