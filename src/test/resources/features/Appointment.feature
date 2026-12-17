Feature: Doctor Appointment Booking

  Scenario: Successfully book a doctor appointment

    Given user opens the appointment application

    When user enters patient details

    And user books an appointment

    Then appointment should be successful

