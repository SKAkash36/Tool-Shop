package page;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class registrationPage {
	
	WebDriver driver;
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	
	@FindBy(xpath ="//*[@id=\"navbarSupportedContent\"]/ul/li[4]/a")
	WebElement signin;
	
	@FindBy(xpath ="/html/body/app-root/div/app-login/div/div/div/div[3]/p/a[1]")
	WebElement reg;
	
	@FindBy(id ="first_name")
	WebElement fname;
	
	@FindBy(id ="last_name")
	WebElement lname;
	
	@FindBy(id ="dob")
	WebElement dob;
	
	@FindBy(id ="street")
	WebElement street;
	
	@FindBy(id ="postal_code")
	WebElement postal;
	
	@FindBy(id ="city")
	WebElement cty;
	
	@FindBy(id ="state")
	WebElement state;
	
	@FindBy(id ="country")
	WebElement con;
	
	@FindBy(id ="phone")
	WebElement phn;
	
	@FindBy(id ="email")
	WebElement mail;
	
	@FindBy(id ="password")
	WebElement pass;
	
	@FindBy(xpath ="/html/body/app-root/div/app-register/div/div/div/form/div/button")
	WebElement btn;
	
	public registrationPage(WebDriver driver) 
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void log()
	{
		signin.click();
		
		wait.until(ExpectedConditions.elementToBeClickable(reg));
		reg.click();
	}
	
	public void regbtn()
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		fname.sendKeys("klein");
		lname.sendKeys("moretti");
		dob.sendKeys("1998-02-28");
		street.sendKeys("Church Street");
		postal.sendKeys("YO1 8BA");
		cty.sendKeys("York");
		state.sendKeys("North Yorkshire");
		con.sendKeys("United Kingdom");
		phn.sendKeys("2359876591");
		mail.sendKeys("kleinmoretti@gmail.com");
		pass.sendKeys("Kle!nmo6itti");
		btn.click();
	}
	
}
