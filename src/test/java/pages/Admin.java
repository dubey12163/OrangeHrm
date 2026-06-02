package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Utilies.ExcelUtility;

public class Admin extends ExcelUtility {
WebDriver driver;
WebDriverWait wait;


public Admin(WebDriver driver) {
	this.driver=driver;
	wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	PageFactory.initElements(driver, this);
}
  @FindBy(xpath="//span[text()='Admin']")
  WebElement Admin;
  @FindBy(xpath="//button[text()=' Add ']")
  WebElement AddButton;
  @FindBy(xpath="(//div[@class='oxd-select-text-input'])[1]")
  WebElement firstSelect;
  @FindBy(xpath="//span[normalize-space()='Admin']")
  List<WebElement> admins;
  @FindBy(xpath="(//div[@class='oxd-select-text-input'])[2]")
  WebElement SecSelect;
  //@FindBy(xpath="//span[text()='Enable']")
  //WebElement Enable;
  @FindBy(xpath="(//input)[2]")
  WebElement Emp_name;
  @FindBy(xpath="(//input[@class='oxd-input oxd-input--active'])[2]")
  WebElement username;
  @FindBy(xpath="(//input[@type='password'])[1]")
  WebElement pass;
  @FindBy(xpath="(//input[@type='password'])[2]")
  WebElement confPass;
  @FindBy(xpath="(//button)[5]")
	WebElement Save;
public void getClickAtadmin() {
	wait.until(ExpectedConditions.elementToBeClickable(Admin)).click();
}
public void getClickAdd() {
	wait.until(ExpectedConditions.elementToBeClickable(AddButton)).click();
}
public void getfirstSelect() throws InterruptedException {
	wait.until(ExpectedConditions.elementToBeClickable(firstSelect)).click();
	admins.get(2).click();
}
public void getSecSelect() {
	wait.until(ExpectedConditions.elementToBeClickable(SecSelect)).click();
	driver.findElement(
		    By.xpath("//span[normalize-space()='Enabled']")
		).click();
}

public void getEmp_name() {
	
	wait.until(ExpectedConditions.elementToBeClickable(Emp_name)).sendKeys("Rameshvar dubey");
}
public void getusername() {
	wait.until(ExpectedConditions.elementToBeClickable(username)).sendKeys("raju@13456");;
}
public void getpass() {
	wait.until(ExpectedConditions.elementToBeClickable(pass)).sendKeys("Dubey@1530");
}
public void getconfPass() {
	wait.until(ExpectedConditions.elementToBeClickable(confPass)).sendKeys("Dubey@1530");
}
//public void getSaveButton() {
//	wait.until(ExpectedConditions.elementToBeClickable(SaveButton)).click();
//
//}

}