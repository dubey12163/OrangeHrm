package hooks;
import
import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Base.BaseClass;
import io.cucumber.java.Before;

public class HooksClass extends BaseClass{
	
	Properties prop=new Properties();
	@Before
	public void setup() {
		FileInputStream st=new FileInputStream("config.properties");
		prop.load(st);
		BaseClass.driver=new ChromeDriver();
		driver.get(prop.getProperty("test.url"));
	
	driver.manage().window().maximize();
	}
	public void teardown() {
		driver.quit();
	}
	

}
