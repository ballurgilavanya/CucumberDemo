Feature: Account Registration

@regression
   Scenario Outline: Successful Account Registration
    Given the user navigates to Register Account page
    When the user enters the "<firstName>", "<lastName>","<telephone>","<password>","<email>" and "<confirmPassword>"
    And the user selects Privacy Policy
    And the user clicks on Continue button
    Then the user should see a message Your Account has been Created  
    
    Examples: 
    
    |firstName|lastName|telephone |password   | email           | confirmPassword|
    |John     |Doe     |1234532111|password123|@gmail.com |password123     |

    
 Scenario Outline: Verify the functionality of Contact Us
 Given the user navigates to Register Account page
 When the user enters the "<firstName>", "<lastName>","<telephone>","<password>","<email>" and "<confirmPassword>"
 And the user selects Privacy Policy
 And the user clicks on Continue button
 Then the user should see a message Your Account has been Created  
 Given the user should see a message Your Account has been created screen
 When user clicks on Contact Us link
 Then user should see the title of the page
 When user enters the "<name>","<email>","<enquiry>" 
 When user clicks on Add To cart button
  
  Examples:
    |firstName|lastName|telephone |password   | email              | confirmPassword| name    |email           |enquiry  |
    |John     |Doe     |1234532111|password123|@gmail.com          |password123     |John Doe |yt@gmail.com      |Test     |
   