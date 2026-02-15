Feature: login home page

Scenario: verify Home page should display
Given Open sauce demo application
When  Enter username "standard_user" in username text box
And  Enter password "secret_sauce" in password textbox
Then Login button should display