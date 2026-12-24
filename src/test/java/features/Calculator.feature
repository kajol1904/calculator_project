Feature: Verify Calculator Application Launch, Arithmetic, and Reset flows
  @kajol
  Scenario: Verify calculator opens successfully
    Given I open the calculator application URL
    Then I Verify the calculator display screen is visible
    And I Verify number buttons from 0 to 9 are displayed
    And I Verify addition, subtraction, multiplication, and division buttons are displayed
    And I Verify clear and equals buttons are available

  Scenario: Verify calculator performs addition correctly
    Given I open the calculator application URL
    When I Enter the number "7"
    And I click the addition button
    And I Enter the number "7"
    And I click the equals button
    Then I Verify the displayed result is "14"

  Scenario: Verify calculator performs subtraction correctly
    Given I open the calculator application URL
    When I Enter the number "20"
    And I click the subtraction button
    And I Enter the number "5"
    And I click the equals button
    Then I Verify the displayed result is "15"

  Scenario: Verify calculator performs multiplication correctly
    Given I open the calculator application URL
    When I Enter the number "10"
    And I click the multiplication button
    And I Enter the number "5"
    And I click the equals button
    Then I Verify the displayed result is "50"

  Scenario: Verify calculator performs division correctly
    Given I open the calculator application URL
    When I Enter the number "30"
    And I click the division button
    And I Enter the number "5"
    And I click the equals button
    Then I Verify the displayed result is "6"

  Scenario: Verify calculator performs division by zero
    Given I open the calculator application URL
    When I Enter the number "12"
    And I click the division button
    And I Enter the number "0"
    And I click the equals button
    Then I Verify an error is displayed

  Scenario: Verify clear C/AC button resets display
    Given I open the calculator application URL
    When I Enter the number "123"
    And I click the clear button
    Then I Verify the display is cleared

  Scenario: Verify calculation performs decimal number
    Given I open the calculator application URL
    When I Enter the number "2.5"
    And I click the addition button
    And I Enter the number "3.5"
    And I click the equals button
    Then I Verify the displayed result is "6"

  Scenario: Verify calculator performs negative number
    Given I open the calculator application URL
    When I Enter the number "10"
    And I click the subtraction button
    And I Enter the number "25"
    And I click the equals button
    Then I Verify the displayed result is "-15"

  Scenario: Verify calculator performs Multiplecalculations
    Given I open the calculator application URL
    When I Enter the number "5"
    And I click the multiplication button and enter "2"
    And I click the addition button and enter "10"
    And I click the equals button
    Then I Verify the displayed result is "20"