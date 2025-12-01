Feature: User Login Functionality


 @Admin
  Scenario Outline: Admin Successful login with valid credentials
    When user login into Application with "<user>" and password "<password>"
    When user login into Application
    Then HomePage is Displayed
    And Search Bar is displayed

    Examples:
      | user  | password |
      | temp1 | pass1    |

      
  @User
  Scenario Outline: user Successful login with valid credentials
    When user Signup into Application
    |Temple|
    |45|
    |9877679087|
    Then HomePage is Displayed
    And Search Bar is displayed
