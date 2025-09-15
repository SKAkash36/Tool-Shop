package report;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class tReport {
	
	WebDriver driver;
	String url ="https://practicesoftwaretesting.com";
	ExtentSparkReporter reporter;
	ExtentReports extent;
	ExtentTest test;
	
	@BeforeTest
	public void sam()
	{
		reporter = new ExtentSparkReporter("C:\\Users\\Adithyan S K\\eclipse-workspace\\toolshop\\report");
		reporter.config().setDocumentTitle("Automation report");
		reporter.config().setReportName("Funtion test");
		reporter.config().setTheme(Theme.DARK);
		
		extent = new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("hostname", "localhost");
		extent.setSystemInfo("os", "Windows11");
		extent.setSystemInfo("Tester name", "me");
		extent.setSystemInfo("browser name", "chrome");
		driver = new ChromeDriver();
	}
	
	@BeforeMethod
	public void eg()
	{	
		driver.manage().window().maximize();
		driver.get(url);
	}
	
	@Test
	public void titleVerification()
	{
		test = extent.createTest("title verification");
		String exp = "Practice Software Testing  Toolshop - v5.0";
		String act = driver.getTitle();
		Assert.assertEquals(act,exp);
	}
	
	@AfterTest
	public void teardown()
	{
		extent.flush();
	}
	
	@AfterMethod
	public void browserClose(ITestResult result) throws IOException
	{
		if(result.getStatus()==ITestResult.FAILURE)
		{
			test.log(Status.FAIL, "test case faild is"+result.getName());
			test.log(Status.FAIL, "test case faild is"+result.getThrowable());
			
			String screenshotPath  = screenshotMethod(driver,result.getName());
			test.addScreenCaptureFromPath(screenshotPath);
		}
		else if(result.getStatus()==ITestResult.SKIP)
		{
			test.log(Status.SKIP, "test case skipped is"+result.getName());
		}
		else if(result.getStatus()==ITestResult.SUCCESS)
		{
			test.log(Status.PASS, "test case passed is"+result.getName());
		}
	}
	
	public static String screenshotMethod(WebDriver driver, String screenshotname) throws IOException 
	{
		File src =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String destination = "C:\\Users\\Adithyan S K\\eclipse-workspace\\toolshop\\screenshot"+ screenshotname +".png";
		FileHandler.copy(src, new File(destination));
		return destination;
	}
	
}
