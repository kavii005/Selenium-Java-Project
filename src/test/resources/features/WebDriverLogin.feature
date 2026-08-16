@Login
Feature: WebDriver Login Page

  Background:
    Given user launches WebDriver page
    And user clicks on loginPortal link
    And user enter valid LoginID webdriver


  @LoginPage
  Scenario: Validate WebDrvier Login page with valid credentials

    And user enter valid password webdriver123
    And user clicks Button
    Then user validates loginMessage success

  @LoginPageFail
    Scenario: Validate unsuccessful login for WebDriver Page
      And user enter valid password webdriver1235
      And user clicks Button
      Then user validates invalid loginMessage fail

   @LoginOutline
    Scenario Outline: Validate login success and fail for Login page
      And user enter valid password <password>
      And user clicks Button
      Then user validates messg <loginMessage>

      Examples:
      |password|loginMessage|
      |webdriver123|validation succeeded|
      |webdriver12 |validation failed   |
      |webdriver1245 |validation failed   |




