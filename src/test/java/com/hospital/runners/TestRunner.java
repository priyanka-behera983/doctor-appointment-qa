package com.hospital.runners;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(

    // Location of Cucumber feature files
    features = "src/test/resources/features",

    // Step definitions and Cucumber Hooks packages
    glue = {
        "com.hospital.stepdefinitions",
        "com.hospital.hooks"
    },

    // Cucumber reporting plugins
    plugin = {
        "pretty",
        "html:target/cucumber-reports/cucumber.html",
        "json:target/cucumber-reports/cucumber.json",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
    },

    // Display console output in readable format
    monochrome = true,

    // Do not execute dry run
    dryRun = false,

    // Publish no online Cucumber report
    publish = false
)

public class TestRunner extends AbstractTestNGCucumberTests {

    // Execute Cucumber scenarios through TestNG
    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {

        return super.scenarios();
    }
}
