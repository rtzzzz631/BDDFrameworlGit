Feature: login page Automation of sauceddemo appplication
Scenario Outline: Check login with valid credentials
Given user is on login page
When user enters valid username and password "<username>" "<password>"
And click on login button
Then user is navigated to homepage





Examples:
|  username              |    password     |
|  standard_user         |    secret_sauce |
|  locked_out_user       |    secret_sauce |
|  problem_user          |    secret_sauce |
|performance_glitch_user |    secret_sauce |
|  error_user            |    secret_sauce |
|  visual_user           |    secret_sauce |