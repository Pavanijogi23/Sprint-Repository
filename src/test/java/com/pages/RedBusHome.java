package com.pages;
 
import java.time.Duration;

 
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.Utility.Reports;
import com.aventstack.extentreports.Status;
import com.stepDefinition.Hooks;
import org.testng.Assert;
public class RedBusHome {
 
    WebDriver driver;
 
    public RedBusHome(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
 
    
//    String actualSource;
//    String actualDest;

 
    public void enterSource(String source) throws InterruptedException {
    	WebElement sourceOption = driver.findElement(By.xpath("//div[contains(text(),'From')]"));
        sourceOption.click(); // or sendKeys if it's an input
//        sourceOption.clear();
//        sourceOption.sendKeys(source);
        Thread.sleep(3000);
        WebElement sourceOption1= driver.findElement(By.xpath("//div[normalize-space()='"+source+"']"));
        sourceOption1.click();
            //driver.findElement(By.xpath("//button[normalize-space()='Add passengers']")).click();
        
        }

 
    public void enterDestination(String destination) throws InterruptedException {
    	WebElement sourceOption = driver.findElement(By.xpath("//div[contains(text(),'To')]"));
    	Thread.sleep(3000);
    	WebElement sourceOption2= driver.findElement(By.xpath("(//div[contains(text(),'"+destination+"')])[1]"));
        sourceOption2.click();
        Thread.sleep(2000);
    }
 
    public void selectDate(String date) throws InterruptedException {
    	driver.findElement(By.xpath("//div[@class='dateWrapper___fc9eaf']")).click();
    	Thread.sleep(2000);
    	driver.findElement(By.xpath("//div[contains(@aria-label,'"+date+"')]")).click();
//        driver.findElement(By.xpath("//button[normalize-space()='Search buses']")).click();
//    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
//    	WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Search buses']")));
//        searchButton.click();
    }
    
//    
    public void selectbus() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Search buses']")));
        searchButton.click();
        
        
        
        
        // Wait for the first bus element to appear in DOM
        WebElement firstBus = wait.until(ExpectedConditions.presenceOfElementLocated(
            By.xpath("(//div[contains(@class,'travelsName')])[1]")
        ));
        Assert.assertTrue(firstBus.isDisplayed(), "First bus is not visible on the results page");

        // Scroll the page until the first bus is visible
        ((JavascriptExecutor) driver).executeScript(
        	    "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", firstBus);
       

        // Ensure it's clickable
        wait.until(ExpectedConditions.elementToBeClickable(firstBus));
        
        firstBus.click();
        Reports.generateReport(driver, Hooks.test, Status.PASS, "firstbus clicked");


        
        // Click using JavaScript to avoid overlay issues
       

        System.out.println(" First bus clicked automatically and seat selection opened!");
    }
}





	 
    
 