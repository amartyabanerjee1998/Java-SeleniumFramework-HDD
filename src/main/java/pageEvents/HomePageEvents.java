package pageEvents;

import java.time.Duration;
import org.openqa.selenium.By;
import org.testng.Assert;

import base.BaseTest;
import utils.CommonFunction;

public class HomePageEvents extends BaseTest{
	//locators of the page
	By loginNavBtn=By.cssSelector("a[href='https://ui.freecrm.co']");
	
	//Object for common functions
	CommonFunction cf=new CommonFunction();
	
	public void navToLoginPage() {
		cf.waitAndClick(loginNavBtn);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		String pageUrl= driver.getCurrentUrl();
		Assert.assertEquals("https://ui.freecrm.com/", pageUrl);
	}
}
