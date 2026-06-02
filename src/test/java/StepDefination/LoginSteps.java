package StepDefination;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.support.ui.WebDriverWait;

import Base.BaseClass;
import hooks.HooksClass;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.loginPage;

public class LoginSteps {
	HooksClass hs;
	Properties prop;
	FileInputStream fis;
	loginPage lp;
	WebDriverWait wait;
	

	@Given("User launch browser")
	public void user_launch_browser() throws IOException {
		
	}

	@When("user open URL from properies file")
	public void user_open_url_from_properies_file() throws IOException {
		fis = new FileInputStream("Features/config.properties");
		prop=new Properties();
		prop.load(fis);
		BaseClass.driver.get(prop.getProperty("test.url"));
	
	} 

	@And("user enter email from properties and password from properties")
	public void user_enter_email_from_properties_and_password_from_properties() {
	 String email=prop.getProperty("test.user");
	 String Pass =prop.getProperty("test.pass");
	 lp=new loginPage(BaseClass.driver);
	 lp.enteremail(email);
	 lp.enterpass(Pass);
	}

	@And("click on login")
	public void click_on_login() {
	 lp.clickbutton();
	}

	@Then("login page title should be OrangeHRM")
	public void login_page_title_should_be() {
lp.getTitle();
	}


	 @Given("user click on propfile")
	 public void user_click_on_profile() {
		 lp=new loginPage(BaseClass.driver);
		 lp.clickOnProfile();
	 }
	 @When("user click on loging button") 
	 public void user_click_on_logout() throws InterruptedException {
		 lp.click_on_logout();
	 
	 }
	 @Then("user see the logout page")
	 public void logout() {
		 lp.getTitle();
	 }


}
