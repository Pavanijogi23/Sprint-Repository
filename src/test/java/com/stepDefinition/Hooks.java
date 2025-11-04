package com.stepDefinition;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.Utility.Reports;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.cucumber.java.BeforeAll;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Hooks {

    private static WebDriver driver;
    private static ExtentReports extent;
    public static ExtentTest test;

    @BeforeAll
    public static void beforeAllTests() {
        // ✅ Manually initialize ExtentReports
        String reportPath = System.getProperty("user.dir") + "/Reports/RedBusReport.html";
        ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
        extent = new ExtentReports();
        extent.attachReporter(spark);
    }

    @AfterAll
    public static void afterAllTests() {
        // ✅ Flush the report after all tests
        if (extent != null) {
            extent.flush();
        }
    }

    @Before
    public void setUp(Scenario scenario) {
        // ✅ Setup WebDriver
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // ✅ Create a test for each scenario
        test = extent.createTest(scenario.getName());
        Reports.test = test; // assign it here
    }


    @After
    public void tearDown(Scenario scenario) {
    	if (driver != null) {
    		if (scenario.isFailed()) {
            // capture screenshot
    		}
    		driver.quit();
    	}
    }


    public static WebDriver getDriver() {
        return driver;
    }

    public static ExtentTest getTest() {
        return test;
    }
}