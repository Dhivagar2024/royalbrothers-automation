Feature: Verify bike availability on Royal Brothers

  Scenario: Verify bikes availability for selected location
    Given user opens Royal Brothers website
    When user selects city "Bangalore"
    And user enters booking time interval
    And user clicks search
    Then applied date and time should be visible
    When user applies location filter "Indiranagar"
    Then user collects bike data and validates location "Indiranagar"


