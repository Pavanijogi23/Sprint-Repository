package com.runner;
 
import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
 
@RunWith(Cucumber.class)
@CucumberOptions(
    features = ".\\src\\test\\java\\com\\Features\\Profile.feature",
    glue = {"com.stepDefinition"},
    tags="@WomenBooking",
  //  plugin = {"pretty", "html:target/cucumber-reports"},
    		plugin= {"pretty","html:Reports/cucumber-reports.html","json:Reports/cucumber-reports.json","junit:Reports/cucumber-reports.xml"},
    monochrome = true
)
public class TestRunner {
	
}