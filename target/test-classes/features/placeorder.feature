Feature:Placeorder

Scenario:Placing the order successfully
Given the user is on the login page
When the user enter username as "<UserName>" and password as "<Password>" and click login buttton
And the user selects the product 
And the user clicks on Add to Cart button
And the user clicks on the Cart icon
And the user clicks on the Checkout button
And the user enters customer information enter firstname as "<FirstName>" and lastname as "<LastName>" and zipcode as "<zipcode>" and click continue button
And the user verifies the product and click Finish button
And the user clicks the logout button 
Then the user validates the login button in the login page


