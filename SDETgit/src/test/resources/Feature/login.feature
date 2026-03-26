Feature: Login functionality of Sauce labs web app

  Scenario Outline: After entering valid user id and password user should be logged in

    Given User is on login page
    When User enters valid "<username>" and "<password>"
    And click on login button
    Then User should be logged in and navigated to home page
    And close the browser

    Examples:
      | username                | password     |
      | standard_user           | secret_sauce |
     