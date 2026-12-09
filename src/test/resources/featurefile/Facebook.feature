Feature: Validation of Facebook Webpage

@smoke
  Scenario: Verifiying the valid userName and Password
    Given usre should open the application
    When user should enter the "<userName>" and "<password>"
    Then verifiying the home page

  Example:
|userName| |password|
|test|  |1|
|=test1| |3|

  @rgression
  Scenario Outline: Verifiying the valid userName and Password
    Given usre should open the application
    When user should enter the "<userName>" and "<password>"
    Then verifiying the home page

    Examples:
      | userName    |  | password      |
      | dsfdsnf     |  | mdsnjdsbf     |
      | jdsbfdskjbf |  | jldsfnsjnfjew |
Feature: Validation of Dashboard

@smoke
  Scenario: Verifiying the valid userName and Password
    Given usre should open the application
    When user should enter the "<userName>" and "<password>"
    Then verifiying the home page

  Example:
|userName| |password|
|test|  |1|
|=test1| |3|

  @rgression
  Scenario Outline: Verifiying the valid userName and Password
    Given usre should open the application
    When user should enter the "<userName>" and "<password>"
    Then verifiying the home page

    Examples:
      | userName    |  | password      |
      | dsfdsnf     |  | mdsnjdsbf     |
      | jdsbfdskjbf |  | jldsfnsjnfjew |
