package com.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WomenBookingPage extends RedBusHome {

    public WomenBookingPage(WebDriver driver) {
        super(driver);
    }

    public void womenOnlyBookingAndSearch() {
       
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

            // Step 1: Click the "Booking for women" option directly
            WebElement womenBookingOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[normalize-space()='Booking for women']")));
            ((JavascriptExecutor) driver).executeScript(
            	    "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", womenBookingOption);
            //new Actions(driver).moveToElement(womenBookingOption).click().perform();
            womenBookingOption.click();

            // Step 2: Wait for and click the "Got it" button in the popup
            WebElement gotItButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(text(), 'Yes, booking for women')]")));
            gotItButton.click();
    }
}


   
           
  

