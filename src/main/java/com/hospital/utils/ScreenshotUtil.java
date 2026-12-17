package com.hospital.utils;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtil {

    public static String captureScreenshot(WebDriver driver, String testName) {

        try {

            // Create screenshots folder if it does not exist
            Files.createDirectories(Paths.get("screenshots"));

            // Generate unique date and time
            String time = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")
            );

            // Create unique screenshot name
            String fileName = testName + "_" + time + ".png";

            // Take screenshot
            File source = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            // Save screenshot
            String destination = "screenshots/" + fileName;

            Files.copy(source.toPath(), Paths.get(destination));

            System.out.println("Screenshot saved: " + destination);

            return destination;

        } catch (Exception e) {

            System.out.println("Screenshot failed: " + e.getMessage());

            return null;
        }
    }
}
