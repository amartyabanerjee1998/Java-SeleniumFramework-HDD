package base;

import java.io.File;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.ITestResult;
import org.testng.annotations.*;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class BaseTest {
	public static WebDriver driver;
	protected static Properties prop;
	public ExtentSparkReporter sparkReporter;
	public ExtentReports report;
	public ExtentTest logger;
	@BeforeTest
	public void reportManager() {
		sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir")+File.separator+"Reports"+File.separator+"FrameworkReport.html");
		report=new ExtentReports();
		report.attachReporter(sparkReporter);
		sparkReporter.config().setTheme(Theme.DARK);
		report.setSystemInfo("HostName: ", "Personal Window PC");
		report.setSystemInfo("UserName: ", "Amartya.Banerjee");
		sparkReporter.config().setDocumentTitle("Automation Test Report");
		sparkReporter.config().setReportName("Selenium Framework Report by Amartya Banerjee");
	}

	@BeforeMethod
	@Parameters("browser")
	public void invokeBrowser(String browser) {
		
		switch (browser.toLowerCase()) {

		case "firefox":
			FirefoxOptions fOptions = new FirefoxOptions();
			driver=new FirefoxDriver(fOptions);  // Selenium Manager auto-downloads driver
			break;

		case "edge":
			EdgeOptions eOptions = new EdgeOptions();
			driver=new EdgeDriver(eOptions);
			break;

		default:
			ChromeOptions cOptions = new ChromeOptions();
			cOptions.addArguments("--remote-allow-origins=*");
			driver=new ChromeDriver(cOptions);
			break;

		}
		driver.manage().window().maximize();
		System.out.println("Browser invoked");
		getURL();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	@AfterMethod
	public void getReport(ITestResult result) {
		if(result.getStatus()==ITestResult.FAILURE) {
			logger.log(Status.FAIL,MarkupHelper.createLabel(result.getName()+" - Testcase Failed", ExtentColor.RED));
			logger.log(Status.FAIL,MarkupHelper.createLabel(result.getThrowable().toString(), ExtentColor.RED));
		}
		else if(result.getStatus()==ITestResult.SKIP) {
			logger.log(Status.SKIP,MarkupHelper.createLabel(result.getName()+" - Testcase Skipped", ExtentColor.YELLOW));
		}
		else if(result.getStatus()==ITestResult.SUCCESS) {
			logger.log(Status.PASS,MarkupHelper.createLabel(result.getName()+" - Testcase Passed", ExtentColor.GREEN));
		}
	}
	@AfterTest
	public void afterTest() {
		report.flush();
		System.out.println("***Good Bye***");
		driver.quit();
	}
	public void getURL() {
		String url=getPropertyKey("url");
		driver.get(url);
	}
	public String getPropertyKey(String key) {
		prop=new Properties();
		String filepath="./src/main/java/utils/config.properties";
		try {
			prop.load(new FileInputStream(filepath));
		}catch (Exception e){
			e.printStackTrace();
		}
		//to get desired value from properties file
		String propKey=prop.getProperty(key);
		return propKey;
	}

}
