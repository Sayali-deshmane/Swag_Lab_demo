Feature: Swag lab Application

  Background:
    Given  user is on login page
    When user enter username "username"
    And wait for 1 second

  Scenario: Sc1-User is enter valid credentials

     And user enter password "password"
    And wait for 1 second
    And user click on login button
    And wait for 1 second
    Then swag page should be visible with logo text "Swag Labs"
    And wait for 1 second

    Scenario: Sc2-User is enter invalid Credentials

    And User enter wrong password "inValidPassword"
      And wait for 1 second
    And user click on login button application
      And wait for 1 second
    Then application throw error message
