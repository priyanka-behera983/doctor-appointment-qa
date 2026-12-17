
package com.hospital.hooks;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.hospital.base.DriverFactory;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;

public class Hooks {

    @After
    public void tearDown(Scenario scenario) {

        WebDriver driver = DriverFactory.getDriver();

        // Capture screenshot only when scenario fails
        if (scenario.isFailed() && driver != null) {

            try {

                byte[] screenshot =
                    ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.BYTES);

                // Attach screenshot to Cucumber report
                scenario.attach(
                    screenshot,
                    "image/png",
                    "Failure Screenshot"
                );

                System.out.println(
                    "Failure screenshot captured successfully!"
                );

            } catch (Exception e) {

                System.out.println(
                    "Screenshot error: " + e.getMessage()
                );
            }
        }

        // Close browser after screenshot capture
        DriverFactory.closeBrowser();

        System.out.println("Browser closed successfully!");
    }
}
