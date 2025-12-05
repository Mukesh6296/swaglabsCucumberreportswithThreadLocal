Feature: checkout after adding items 

Scenario: checkout the added items from the cart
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
And close the browser

Scenario: cancel after adding items from the cart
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
Then Click cancel button takes back to cart page
And close the browser

Scenario: complete checkout after adding items 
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
And close the browser