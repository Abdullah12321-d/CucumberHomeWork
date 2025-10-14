
Feature: update User Informatica




 Background:
   Given user Navigate to awesomeqa web and login with same account
   Then the user see the My Account header

  @update @smoke
  Scenario: update the email user
    Given the user is Navigating to Edit Information page
    When the user Update the email
    Then the user see the  Success massge
    And close browser

  @update @smoke
  Scenario: update the password of the user
    Given the user is Navigating to password page
    When the user Update the password
    Then the user see the password has been successfully updated massage
    And close browser

  @search @smoke
  Scenario: Search for a iphone
    Given the user is Navigating to home page
    When Search for a iphone
    Then the user see the imeg of the iphone
    And close browser

  @logout @smoke
  Scenario: Log out
    When the user log out from the web
    Then the user see the  Account Log out massge
    And close browser