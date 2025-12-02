Feature: User Login Functionality
Background:
Given Setup Database

 
  Scenario Outline: Successful login with valid credentials
    When user login into Application with "<user>" and password "<password>"
    When user login into Application
    Then HomePage is Displayed
    And Search Bar is displayed

    Examples:
      | user  | password |
      | temp1 | pass1    |
      | temp2 | pass2    |
      
  
  Scenario Outline: Successful login with valid credentials
    When user Signup into Application
    |Temple|
    |45|
    |9877679087|
    Then HomePage is Displayed
    And Search Bar is displayed
