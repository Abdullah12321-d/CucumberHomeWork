@calculatorThreeCases
Feature: arithmetic operations application

  As a user
  I want to do arithmetic operations
  so I can calculate numbers

  Background: I have calculator
    Given I have calculator

  @addition
  Scenario: Add two numbers
    When I add num1 and num2 on my calculator
    Then the result should be 23

  @subtraction
  Scenario: Subtract two numbers and the result is negative
    When I subtract num1 and num2
    Then the result should be a negative number

  @division
  Scenario: Divide two numbers
    When I divide num1 and num2
    Then  the result should be error