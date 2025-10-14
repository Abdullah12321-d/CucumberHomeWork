
Feature: Create a user and Register


  Task 3: Use Background and Tags
  Objective: Practice using Background for common steps and organize tests with tags.
  Instructions:
  1. Create a new feature file called userManagement.feature
  2. Add a Background section that includes:
  Opening a browser
  Navigating to a user management page
  3. Create four scenarios for user operations:
  Create a new user (tag: @smoke, @create)
  Update existing user (tag: @update)
  Delete a user (tag: @delete, @critical)
  Search for a user (tag: @smoke, @search)
  4. Ensure Background steps are NOT repeated in individual scenarios
  5. Create step definitions for all steps
  6. Modify your Runner class to run only scenarios tagged with @smoke
  7. Run and verify only the appropriate scenarios execute
  8. Change tags to run @critical scenarios and verify





@Create
Scenario: Create a new user
    Given the user is on the awesomeqa web
    And the user is Navigating to the Register Account page
    When the user enter valid data
    Then the user is Navigating to Success page
    And close browser


Scenario: Search for a iphone
    Given the user is Navigating to home page
    When Search for a iphone
    Then the user see the imeg of the iphone
  And close browser








