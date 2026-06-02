package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Recuitment {
	WebDriver driver;
	WebDriverWait wait;
	public Recuitment(WebDriver driver) {
		this.driver=driver;
		wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath="(//span)[5]")
	WebElement Requitment;
	@FindBy(xpath="//div[@class='orangehrm-header-container']//i")
	WebElement Add;
	@FindBy(xpath="//input[@name='firstName']")
	WebElement firstName;
	@FindBy(xpath="//input[@name='middleName']")
	WebElement  middleName;
	@FindBy(xpath="//input[@name='lastName']")
	WebElement  lastName;
	@FindBy(xpath="(//input[@class='oxd-input oxd-input--active'])[2]")
	WebElement  Email;
	@FindBy(xpath="(//input[@class='oxd-input oxd-input--active'])[3]")
	WebElement  contact;
	@FindBy(xpath="//input[@type='file']")
	WebElement  Browse;
	@FindBy(xpath="(//input)[8]")
	WebElement keywords;
	@FindBy(xpath="//textarea[1]")
	WebElement textarea;
	@FindBy(xpath="(//button)[5]")
	WebElement Save;
	public void getRequitmentPage() {
		Requitment.click();
	}
	public void getAdd() {
		Add.click();
	}
	public void getFirstname() throws InterruptedException {
		firstName.sendKeys("raju");
	
		middleName.sendKeys("lal");
	
		lastName.sendKeys("dubey");
	Thread.sleep(5000);
		Email.sendKeys("raju1@gmail.com");

		contact.sendKeys("8725469890");
Thread.sleep(5000);

		Browse.sendKeys("C:\\Users\\RD\\Desktop\\CV.docx");

		keywords.sendKeys("test2");
	
		textarea.sendKeys("test3 jewnfnerjfn4nff emfnjn4");
	}
	public void getclick() {
		Save.click();
	}
	
	
	
		
	

}
