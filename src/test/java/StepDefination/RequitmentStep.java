package StepDefination;

import org.openqa.selenium.WebDriver;

import Base.BaseClass;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.Recuitment;

public class RequitmentStep {
	Recuitment rc;
	WebDriver driver=BaseClass.driver;

	@Given("user click on requitment menu.")
	public void user_click_on_requitment_menu() {
rc=new Recuitment(driver);
rc.getRequitmentPage();
		
	}

	@When("user click on add button.")
	public void user_click_on_add_button() {
	    rc.getAdd();
	}

	@And("user enter all details from excel sheet")
	public void user_enter_all_details_from_excel_sheet() throws InterruptedException {
	  rc.getFirstname();
	}

	@And("user click save button")
	public void user_click_save_button() {
	    if(rc == null) {
	        rc = new Recuitment(driver);
	    }
	   rc.getclick();
	}

	@Then("user see the details add successfully;")
	public void user_see_the_details_add_successfully() throws InterruptedException {

System.out.println(driver.getTitle());
	}




}
