
Feature: Login Functionality for OrangeHRM Website

  As a user of the OrangeHRM website
  I want to be able to log in with my account
  So that I can access HR account-related features 

  Background:
    Given I am on the OrangeHRM login page

  Scenario: Successful login with valid credentials
    When I have entered a valid username and password
    And I click on the login button
    Then I should be logged in successfully
