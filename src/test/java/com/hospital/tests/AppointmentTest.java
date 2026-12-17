package com.hospital.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.hospital.base.BaseTest;
import com.hospital.base.DriverFactory;
import com.hospital.pages.AppointmentPage;

public class AppointmentTest extends BaseTest {

    // TEST 1: Successful appointment booking
    @Test(priority = 1)
    public void verifySuccessfulAppointmentBooking() {

        AppointmentPage appointment =
                new AppointmentPage(DriverFactory.getDriver());

        appointment.enterPatientName("Rahul");
        appointment.enterEmail("rahul@gmail.com");
        appointment.enterPhone("9876543210");

        appointment.selectDoctor("Cardiologist");
        appointment.enterDate("2027-01-15");
        appointment.enterTime("10:00 AM");

        appointment.clickBookAppointment();

        String actualMessage = appointment.getSuccessMessage();

        Assert.assertTrue(
                actualMessage.contains("Appointment Booked Successfully!"),
                "Appointment booking failed"
        );
    }


    // TEST 2: Patient name validation
    @Test(priority = 2)
    public void verifyPatientNameFieldValidation() {

        AppointmentPage appointment =
                new AppointmentPage(DriverFactory.getDriver());

        appointment.enterEmail("rahul@gmail.com");
        appointment.enterPhone("9876543210");

        appointment.selectDoctor("Dentist");
        appointment.enterDate("2027-01-15");
        appointment.enterTime("11:00 AM");

        Assert.assertFalse(
                appointment.isFormValid(),
                "Form should not be valid without patient name"
        );
    }


    // TEST 3: Invalid phone number
    @Test(priority = 3)
    public void verifyInvalidPhoneNumber() {

        AppointmentPage appointment =
                new AppointmentPage(DriverFactory.getDriver());

        appointment.enterPatientName("Rahul");
        appointment.enterEmail("rahul@gmail.com");
        appointment.enterPhone("12345");

        appointment.selectDoctor("Cardiologist");
        appointment.enterDate("2027-01-15");
        appointment.enterTime("02:00 PM");

        Assert.assertFalse(
                appointment.isFormValid(),
                "Form should not accept an invalid phone number"
        );
    }


    // TEST 4: Invalid email validation
    @Test(priority = 4)
    public void verifyInvalidEmail() {

        AppointmentPage appointment =
                new AppointmentPage(DriverFactory.getDriver());

        appointment.enterPatientName("Rahul");
        appointment.enterEmail("rahulgmail.com");
        appointment.enterPhone("9876543210");

        appointment.selectDoctor("Dermatologist");
        appointment.enterDate("2027-01-15");
        appointment.enterTime("10:00 AM");

        Assert.assertFalse(
                appointment.isFormValid(),
                "Form should not accept an invalid email"
        );
    }


    // TEST 5: Empty doctor selection
    @Test(priority = 5)
    public void verifyEmptyDoctorSelection() {

        AppointmentPage appointment =
                new AppointmentPage(DriverFactory.getDriver());

        appointment.enterPatientName("Rahul");
        appointment.enterEmail("rahul@gmail.com");
        appointment.enterPhone("9876543210");

        // Doctor is not selected

        appointment.enterDate("2027-01-15");
        appointment.enterTime("11:00 AM");

        Assert.assertFalse(
                appointment.isFormValid(),
                "Form should not be valid without doctor selection"
        );
    }


    // TEST 6: Past appointment date validation
    @Test(priority = 6)
    public void verifyPastAppointmentDate() {

        AppointmentPage appointment =
                new AppointmentPage(DriverFactory.getDriver());

        appointment.enterPatientName("Rahul");
        appointment.enterEmail("rahul@gmail.com");
        appointment.enterPhone("9876543210");

        appointment.selectDoctor("Dentist");
        appointment.enterDate("2020-01-01");
        appointment.enterTime("02:00 PM");

        Assert.assertFalse(
                appointment.isFormValid(),
                "Form should not accept a past appointment date"
        );
    }


    // TEST 7: Duplicate appointment booking
    @Test(priority = 7)
    public void verifyDuplicateAppointmentBooking() {

        AppointmentPage appointment =
                new AppointmentPage(DriverFactory.getDriver());

        // First appointment booking

        appointment.enterPatientName("Rahul");
        appointment.enterEmail("rahul@gmail.com");
        appointment.enterPhone("9876543210");

        appointment.selectDoctor("Cardiologist");
        appointment.enterDate("2027-01-15");
        appointment.enterTime("10:00 AM");

        appointment.clickBookAppointment();

        String firstMessage = appointment.getSuccessMessage();

        Assert.assertTrue(
                firstMessage.contains("Appointment Booked Successfully!"),
                "First appointment should be booked"
        );


        // Second booking with same details

        appointment.clickBookAppointment();

        String secondMessage = appointment.getSuccessMessage();

        Assert.assertTrue(
                secondMessage.contains("Appointment Already Booked!"),
                "Duplicate appointment should not be allowed"
        );
    }

}

