package StepDef;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import org.junit.Assert;

import io.cucumber.java.en.*;
import pages.loginPage;

public class StepDefinations {




		public WebDriver driver;
		public loginPage lp;

		@Given("User launch browser")
		public void user_launch_browser() {
		    driver = new ChromeDriver();
		    driver.manage().window().maximize();
		    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		    lp = new loginPage(driver);   
		}

		

		@When("user open URL {string}")
		public void user_open_url(String url) {
			driver.get(url); 
			}
		@When("user enter email as {string} and password as {string}") 
		public void user_enter_email_as_and_password_as(String email, String password) {
			lp.enteremail(email); 
			lp.enterpass(password); 
			}
		@When("click on login") 
		public void click_on_login() {
			lp.clickbutton(); 
			}
		@Then("login page title should be {string}")
		public void login_page_title_should_be(String expectedTitle) {
			String actualTitle = driver.getTitle(); 
			if (!actualTitle.equals(expectedTitle)) { 
				throw new AssertionError("Expected: " + expectedTitle + " but got: " + actualTitle);
				} 
			driver.quit();
			} 
		}
		