Feature: User Login

    Background:
        Given User is on the login page

    Scenario Outline: Successful login with multiple accounts
        When User enter username "standard_user "
        And User enter password "secret_sauce"
        And User click the submit button
        Then User is successfully redirected to the landing page

    Examples:
        | username      | password     |
        | standard_user | secret_sauce |