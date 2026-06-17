Feature:PhonePDA 

Scenario: Successfully navigating to PhonePDA Page 
Given User is on NopCommerce Page
When user clicks on PhonePDA link
Then user should be redirected to PhonePDA page sccessfully
And user should see the title of the page 
When user clicks on Add To cart button
When user clicks on Add to Wishlist butto
And compare the products
Then user should be navigated to Product Comparison page Successfully
And remove the products from comparison list
