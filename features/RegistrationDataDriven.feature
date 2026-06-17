Feature: Account Registration

@regression
   Scenario Outline: Successful Account Registration
    Given the user navigates to Register Account page
    When the user enters the details
    And the user selects Privacy Policy
    And the user clicks on Continue button
    Then the user should see a message Your Account has been Created  
    
    Examples: 
    
    |firstName|lastName|telephone |password   | email           | confirmPassword|
    |John     |Doe     |1234532111|password123|@gmail.com |password123     |

    
 