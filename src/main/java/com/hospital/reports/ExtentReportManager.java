package com.hospital.reports;

import java.nio.file.Files;
import java.nio.file.Paths;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

    public static ExtentReports extent;

    public static ExtentReports getInstance() {

        if (extent == null) {

            try {

                Files.createDirectories(Paths.get("reports"));

                ExtentSparkReporter reporter =
                        new ExtentSparkReporter(
                                "reports/ExtentReport.html"
                        );

                extent = new ExtentReports();

                extent.attachReporter(reporter);

                extent.setSystemInfo("Tester", "QA Automation");

                extent.setSystemInfo("Browser", "Chrome");

                extent.setSystemInfo("Language", "Java");

            } catch (Exception e) {

                throw new RuntimeException(e);

            }
        }

        return extent;
    }
}
