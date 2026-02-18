package QA.BasePage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class Basetest {
	
	WebDriver driver;
	
	@BeforeMethod
	public void Start()
	{
	 driver = new ChromeDriver();
	 driver.get("https://bescom.trm.ieasybill.com");
	 driver.manage().window().maximize();
	 
	}

	@AfterMethod
	public void End()
	{
		driver.quit();
	}
}
