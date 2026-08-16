Feature: WebDriver university - Contact us page

  @contact_us
  Scenario: Validate successful submission - user enters data

    Given launch webdriver Page
    When user enters a unique name
    And user enters a last name
    And user enters an emailAddress
    And user enters a comment
    And user clicks submitButton
    Then user validates a successful message

  @ContactUsScenario
    Scenario: Validate successful submission with Specific data

      Given launch webdriver Page
      When user enters a name Siya
      And user enters a last name Singh
      And user enters an emailAddress kavi.005jan@gmail.com
      And user enters a comment "Hello how are you?"
      And user clicks submitButton
   #   Then user validates a successful message
