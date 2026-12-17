package com.hospital.base;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class BaseTest {

    @BeforeMethod
    public void setup() {

        DriverFactory.initializeBrowser();

        String filePath = System.getProperty("user.dir")
                + "/src/main/resources/appointment-form.html";

        DriverFactory.getDriver().get(
                new java.io.File(filePath).toURI().toString()
        );
    }

    @AfterMethod
    public void tearDown() {

        DriverFactory.closeBrowser();

    }
}



