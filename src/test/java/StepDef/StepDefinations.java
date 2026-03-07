package StepDef;
import com.aventstack.extentreports.ExtentReports; 
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import Utilies.ExtentManager;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.junit.Assert;

import io.cucumber.java.en.*;
import pages.loginPage;

public class StepDefinations {




	public WebDriver driver;
	public loginPage lp;
	ExtentReports extent = ExtentManager.getInstance();
	ExtentTest test;

	@Given("User launch browser")
	public void user_launch_browser() {
	    test = extent.createTest("Launch Browser");
	    driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    lp = new loginPage(driver);
	    test.log(Status.PASS, "Browser launched successfully");
	}

	@When("user open URL {string}")
	public void user_open_url(String url) {
	    driver.get(url);
	    test.log(Status.PASS, "Opened URL: " + url);
	}

	@When("user enter email as {string} and password as {string}")
	public void user_enter_email_as_and_password_as(String email, String password) throws IOException {
	    lp.enteremail(email);
	    lp.enterpass(password);
	    test.log(Status.PASS, "Entered email and password");

	    // Screenshot attach
	    TakesScreenshot st = (TakesScreenshot) driver;
	    File source = st.getScreenshotAs(OutputType.FILE);
	    File target = new File("./target/sceen1.png");
	    FileUtils.copyFile(source, target);
	    test.addScreenCaptureFromPath("./target/sceen1.png");
	}

	@When("click on login")
	public void click_on_login() {
	    lp.clickbutton();
	    test.log(Status.PASS, "Clicked on login button");
	}

	@Then("login page title should be {string}")
	public void login_page_title_should_be(String expectedTitle) {
	    String actualTitle = driver.getTitle();
	    if (!actualTitle.equals(expectedTitle)) {
	        test.log(Status.FAIL, "Expected: " + expectedTitle + " but got: " + actualTitle);
	        throw new AssertionError("Expected: " + expectedTitle + " but got: " + actualTitle);
	    } else {
	        test.log(Status.PASS, "Login successful, title matched: " + actualTitle);
	    }
	    driver.quit();
	}
}