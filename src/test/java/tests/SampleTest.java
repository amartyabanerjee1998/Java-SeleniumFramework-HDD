package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pageEvents.HomePageEvents;

public class SampleTest extends BaseTest{
	HomePageEvents homePage=new HomePageEvents();
  @Test
  public void verifyLoginPage() {
	  logger=report.createTest("Login Page Validation");
	  homePage.navToLoginPage();
  }
}
