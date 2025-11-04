package com.stepDefinition;

import org.openqa.selenium.WebDriver;

import com.pages.FilterPage;
import com.pages.RedBusHome;
import com.pages.WomenBookingPage;
import com.Utility.ExcelReader;
import com.Utility.Reports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BusBooking {
	ExtentTest test;

    WebDriver driver = Hooks.getDriver();
    RedBusHome busSearchPage;
//    ExcelReader read = new ExcelReader(".\\src\\test\\resources\\ExcelData\\redbus.xlsx");
    ExcelReader read = new ExcelReader(".\\src\\test\\resources\\ExcelData\\filters.xlsx");
    

    @Given("user launches the RedBus application")
    public void launchRedBusApp() throws InterruptedException {
        ExtentTest test;
//        Reports.generateReport(driver, Hooks.getTest(), Status.PASS, "Step message here");
//		
//        Reports.generateReport(driver, Hooks.getTest(), Status.FAIL, "Step failed message");
//       
        driver.get("https://www.redbus.in/");
        Thread.sleep(3000);
        busSearchPage = new RedBusHome(driver);
        
//        Hooks.getTest().info(" RedBus application launched successfully.");
    }

    @When("I read data from Excel using {string}")
    public void readBusSearchDataFromExcel(String rownum) throws InterruptedException {
        int r = Integer.parseInt(rownum);
        String source = read.getcelldata(0, r, 0);
        String destn = read.getcelldata(0, r, 1);
        String date = read.getcelldata(0, r, 2);

        System.out.println("Source from Excel: " + source);
        System.out.println("Destination from Excel: " + destn);
        System.out.println("Date from Excel: " + date);

        busSearchPage.enterSource(source);
        busSearchPage.enterDestination(destn);
        busSearchPage.selectDate(date);

//        Hooks.getTest().info(" Entered source, destination, and date from Excel.");
    }


    @Then("bus search results should be displayed")
    public void selectBus() {
    	try {
    		busSearchPage.selectbus();
    		Reports.generateReport(driver, Hooks.test, Status.PASS, "Bus search results displayed.");
    	} catch (Exception e) {
    		Reports.generateReport(driver, Hooks.test, Status.FAIL, " Bus search failed: " + e.getMessage());
    	}
    }




    @And("user switches to booking for women")
    public void switchToWomenBooking() {
    	WomenBookingPage womenPage = new WomenBookingPage(driver);
    	womenPage.womenOnlyBookingAndSearch();
    	Reports.generateReport(driver, Hooks.getTest(), Status.PASS, "Switched to women-only booking mode");
    }
    

    @And("user applies AC and Sleeper filters")
    public void applyFilters() {
    	FilterPage filterPage = new FilterPage(driver);
    	filterPage.applyACAndSleeperFilters();
    	Reports.generateReport(driver, Hooks.getTest(), Status.PASS, "Filters applied");
    }



}