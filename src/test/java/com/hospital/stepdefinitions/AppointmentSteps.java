package com.hospital.stepdefinitions;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.hospital.base.DriverFactory;
import com.hospital.pages.AppointmentPage;
import com.hospital.utils.ConfigReader;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AppointmentSteps {

    // Declare WebDriver
    private WebDriver driver;

    // Create AppointmentPage object
    private AppointmentPage appointmentPage;

    // STEP 1: Open browser before every scenario
    @Before
    public void openBrowser() {

        // Launch Chrome browser
    	DriverFactory.initializeBrowser();

        // Get browser instance
        driver = DriverFactory.getDriver();

        // Open Doctor Appointment application
        driver.get(ConfigReader.getApplicationUrl());

        // Create AppointmentPage object
        appointmentPage = new AppointmentPage(driver);
    }

    // STEP 2: Verify application is opened
    @Given("user opens the appointment application")
    public void userOpensTheAppointmentApplication() {

        String actualTitle = driver.getTitle();

        Assert.assertTrue(
            actualTitle.contains("Doctor"),
            "Doctor Appointment application is not opened"
        );

        System.out.println(
            "Doctor Appointment application opened successfully"
        );
    }

    // STEP 3: Enter patient details
    @When("user enters patient details")
    public void userEntersPatientDetails() {

        appointmentPage.enterPatientName("Cucumber Patient");

        appointmentPage.enterEmail("cucumber@example.com");

        appointmentPage.enterPhone("9876543210");

        appointmentPage.selectDoctor("Cardiologist");

        // Select a date 7 days from today
        String appointmentDate = LocalDate.now()
                .plusDays(7)
                .format(DateTimeFormatter.ISO_LOCAL_DATE);

        appointmentPage.enterDate(appointmentDate);

        appointmentPage.enterTime("10:00 AM");

        System.out.println("Patient details entered successfully");
    }

    // STEP 4: Click Book Appointment button
    @When("user books an appointment")
    public void userBooksAnAppointment() {

        appointmentPage.clickBookAppointment();

        System.out.println("Book Appointment button clicked");
    }

    // STEP 5: Verify appointment confirmation
    @Then("appointment should be successful")
    public void appointmentShouldBeSuccessful() {

        String actualMessage = appointmentPage.getSuccessMessage();

        Assert.assertTrue(
            actualMessage.contains("Cucumber Patient"),
            "Appointment booking confirmation not displayed"
        );

        Assert.assertTrue(
            actualMessage.contains("Appointment Booked Successfully"),
            "Success message is incorrect"
        );

        System.out.println("Appointment booked successfully!");

        System.out.println(actualMessage);
    }

    // STEP 6: Close browser after scenario
    @After
    public void closeBrowser() {

        DriverFactory.closeBrowser();

        System.out.println("Browser closed successfully");
    }
}


