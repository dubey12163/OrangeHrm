package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Base.BaseClass;
import junit.framework.Assert;

public class loginPage {

    WebDriverWait wait;
    WebDriver driver;

    public loginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @FindBy(name="username")
    WebElement username;

    @FindBy(name="password")
    WebElement password;

    @FindBy(xpath="//button[@type='submit']")
    WebElement loginbutton;

    @FindBy(xpath="//img[contains(@class,'oxd-userdropdown-img')]")
    WebElement profile;

    @FindBy(xpath="//a[contains(text(),'Logout')]")
    WebElement logout;

    public void enteremail(String email) {
        wait.until(ExpectedConditions.elementToBeClickable(username)).sendKeys(email);
    }

    public void enterpass(String pass) {
        wait.until(ExpectedConditions.elementToBeClickable(password)).sendKeys(pass);
    }

    public void clickbutton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginbutton)).click();
    }

    public void getTitle() {
        String title = BaseClass.driver.getTitle();
        //System.out.println(title);
        Assert.assertEquals(title, "OrangeHRM");
    }

    public void clickOnProfile() {
        wait.until(ExpectedConditions.elementToBeClickable(profile)).click();
    }

    public void click_on_logout() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(logout)).click();
        Thread.sleep(5000);
    }
}