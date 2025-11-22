package utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BaseTest;

public class CommonFunction extends BaseTest{
	public WebElement elem;

	public void waitAndClick(By Element) {
		elem=driver.findElement(Element);
		waitForClickable(driver, Element, 15);
		elem.click();
		
	}
	public static WebElement waitForClickable(WebDriver driver, By locator, int timeoutInSeconds) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
	    return wait.until(ExpectedConditions.elementToBeClickable(locator));
	}

}
