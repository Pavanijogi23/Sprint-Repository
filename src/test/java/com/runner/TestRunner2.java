package com.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = ".\\src\\test\\java\\com\\Features\\Profile.feature", // Path to feature files
        glue = {"com.stepDefinition"},           // Step Definitions + Hooks package
        plugin = {
                "pretty", 
                "html:target/cucumber-reports/cucumber.html", 
                "json:target/cucumber-reports/cucumber.json"
        },
        monochrome = true
)
public class TestRunner2 extends AbstractTestNGCucumberTests {
}