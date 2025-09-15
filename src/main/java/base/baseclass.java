package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;

public class baseclass {
	
	public WebDriver driver;
	public String url ="https://practicesoftwaretesting.com";
	
	@BeforeTest
	public void start()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
	}
}