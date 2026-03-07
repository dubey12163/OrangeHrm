package Runners;

import org.junit.runner.RunWith;

import Utilies.ExtentManager;

import org.junit.BeforeClass;
import org.junit.AfterClass;

import io.cucumber.junit.Cucumber;         
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = ".//Features/login.feature",
    glue = "StepDef",
    dryRun = false,
    monochrome = true,
    plugin = {"pretty","html:target/cucumber-report/report1.html"}
)
public class Runner {
    @BeforeClass 
    public static void setup() { 
        ExtentManager.getInstance(); // report start
    } 

    @AfterClass
    public static void tearDown() {
        ExtentManager.getInstance().flush(); // report end
    }
}
