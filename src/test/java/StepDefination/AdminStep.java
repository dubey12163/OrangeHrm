package StepDefination;

import org.openqa.selenium.WebDriver;

import Base.BaseClass;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.Admin;

public class AdminStep {
	Admin ad;
	WebDriver driver=BaseClass.driver;

	@Given("user click on admin menu.")
	public void user_click_on_admin_menu() {
	   ad=new Admin(driver);
	   ad.getClickAtadmin();
	}
	@When("user click on adds button.")
	public void user_click_on_adds_button() {
		ad.getClickAdd();
	}
	@And("user enter all detail.")
	public void user_enter_all_detail() throws InterruptedException {
	 ad.getfirstSelect();
	 ad.getSecSelect();
	 ad.getEmp_name();
	 ad.getusername();
	 ad.getpass();
	 ad.getconfPass();
	}
	




}
