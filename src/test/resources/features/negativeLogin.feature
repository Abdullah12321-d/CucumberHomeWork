@negative
Feature: Using Scenario Outline with multiple negative test cases.


  Background: go to web
    Given user viset https://claruswaysda.github.io/signIn.html


    Scenario Outline: t tests all possible negative scenarios
      Given user Enter Username  "<Username>"
      And user Enter Password "<Password>"
      And the user click sign in
      Then assert The Error masssge "<Username>" "<Password>"
      And close browser
      Examples:
      |Username| Password|
      |Abdullah| |
      ||asdgf_324e@ |
      | | |
      |A|ABD123_87* |
      |Abdullah| Q|
