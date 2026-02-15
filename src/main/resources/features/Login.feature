Feature: login Functionaliy

#  Background:
#    Given Open sauce demo application
#  Rule:
#  login with valid crednetials only
  Scenario: verify login button is display

  //  Given Open sauce demo application
    When Enter username "standard_user" in username textbox
    But  Enter password "secret_sauce" in password textbox
    Then Login button should display


  @p1
  Scenario: verify enter passoword in password textbox

  // Given Open sauce demo application
  //When  Enter password in password textbox
    But  Enter password "secret_sauce" in password textbox
    Then Login button should display


  @smoke
  Scenario: verify login valid credentials

    Given Open sauce demo application
    When Enter username "standard_user" in username textbox
    But  Enter password "secret_sauce" in password textbox
    When  click on login button

  @negative
  Scenario Outline: verify login invalid credentials

    Given Open sauce demo application
    When Enter username "<username>" in username textbox
    But  Enter password "<password>" in password textbox
    When  click on login button
    Examples:
      | username      | password     |
      | standard_user | invalid      |
      | invalid       | secret_sauce |
      | invalid       | invalid      |
