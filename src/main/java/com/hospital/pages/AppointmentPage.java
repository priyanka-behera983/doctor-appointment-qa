package com.hospital.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.Select;

public class AppointmentPage {

    WebDriver driver;

    // 1. Locators
    By patientName = By.id("patientName");
    By email = By.id("email");
    By phone = By.id("phone");
    By doctor = By.id("doctor");
    By date = By.id("date");
    By time = By.id("time");

    By bookButton = By.id("bookAppointment");
    By successMessage = By.id("message");
    By appointmentForm = By.id("appointmentForm");

    // 2. Constructor
    public AppointmentPage(WebDriver driver) {
        this.driver = driver;
    }

    // 3. Enter patient name
    public void enterPatientName(String name) {
        driver.findElement(patientName).sendKeys(name);
    }

    // 4. Enter email
    public void enterEmail(String mail) {
        driver.findElement(email).sendKeys(mail);
    }

    // 5. Enter phone number
    public void enterPhone(String number) {
        driver.findElement(phone).sendKeys(number);
    }

    // 6. Select doctor
    public void selectDoctor(String doctorName) {
        Select select = new Select(driver.findElement(doctor));
        select.selectByVisibleText(doctorName);
    }

    // 7. Enter appointment date
    public void enterDate(String appointmentDate) {
        driver.findElement(date).sendKeys(appointmentDate);
    }

    // 8. Select appointment time
    public void enterTime(String appointmentTime) {
        Select select = new Select(driver.findElement(time));
        select.selectByVisibleText(appointmentTime);
    }

    // 9. Click booking button
    public void clickBookAppointment() {
        driver.findElement(bookButton).click();
    }

    // 10. Get success or error message
    public String getSuccessMessage() {
        return driver.findElement(successMessage).getText().trim();
    }

    // 11. Check HTML form validation
    public boolean isFormValid() {

        WebElement form = driver.findElement(appointmentForm);

        JavascriptExecutor js = (JavascriptExecutor) driver;

        Boolean isValid = (Boolean) js.executeScript(
                "return arguments[0].checkValidity();",
                form
        );

        return isValid;
    }

}
