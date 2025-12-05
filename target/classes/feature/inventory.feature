Feature: Inventory scenario sort, add items 

Scenario: Login and  sort the items in the inventory page
Given Launch the browser 
And Load the url
And Enter the username as 'standard_user'
And Enter the password as 'secret_sauce'
When Click on Login button
Then It should be logged in
And Click on the dropdown to sort the items low to high
And close the browser

Scenario: Add the very firt item in the inventory page adfter sorting low to high
Given Launch the browser 
And Load the url
And Enter the username as 'standard_user'
And Enter the password as 'secret_sauce'
When Click on Login button
Then It should be logged in
And Click on the dropdown to sort the items low to high
Then Add the First Item from the listed product
And close the browser

Scenario: Add the least priced product to the cart
Given Launch the browser 
And Load the url
And Enter the username as 'standard_user'
And Enter the password as 'secret_sauce'
When Click on Login button
Then It should be logged in
And Click on the dropdown to sort the items low to high
Then Add the least priced  Item from the listed product
And close the browser

Scenario: Add the Highest priced product to the cart
Given Launch the browser 
And Load the url
And Enter the username as 'standard_user'
And Enter the password as 'secret_sauce'
When Click on Login button
Then It should be logged in
And Click on the dropdown to sort the items high to low
Then Add the highest priced  Item from the listed product
And close the browser

Scenario: Add multiple items and verify they are added in the cart 
Given Launch the browser 
And Load the url
And Enter the username as 'standard_user'
And Enter the password as 'secret_sauce'
When Click on Login button
Then It should be logged in
And  Add the first three items 
Then Verify in the cart shows 3 items added
And close the browser

@Runthis
Scenario: lauch social media verify and close them 
Given Launch the browser 
And Load the url
And Enter the username as 'standard_user'
And Enter the password as 'secret_sauce'
When Click on Login button
Then It should be logged in
And scroll down to the footer of the page 
Then verify the social media links where present
Then close the site one by one
And close the browser

