package com.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FilterPage {
    WebDriver driver;

    public FilterPage(WebDriver driver) {
        this.driver = driver;
    }

    public void applyACAndSleeperFilters() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        try {
            // Apply AC filter
            WebElement acFilter = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//i[contains(@class, 'icon-ac_1')]")));
            acFilter.click();
            System.out.println("Applied AC filter.");

            // Apply Sleeper filter
            WebElement sleeperFilter = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//i[contains(@class, 'icon-st_2')]")));
            sleeperFilter.click();
            System.out.println(" Applied Sleeper filter.");

        } catch (Exception e) {
            System.out.println(" Failed to apply filters: " + e.getMessage());
        }
    }
}
