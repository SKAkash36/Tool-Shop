package page;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class loginPage {
	
	WebDriver driver;
	
	WebDriverWait wait;
	
	@FindBy(xpath ="//*[@id=\"navbarSupportedContent\"]/ul/li[4]/a")
	WebElement sign;
	
	@FindBy(xpath ="//*[@id=\"password\"]")
	WebElement lpass;
	
	@FindBy(xpath ="/html/body/app-root/div/app-login/div/div/div/form/div[3]/input")
	WebElement lbtn;
	
	@FindBy(xpath ="//*[@id=\"Layer_1\"]")
	WebElement home;
	
	public loginPage(WebDriver driver) 
	{
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}

	public void signin()
	{
		sign.click();
	}
	
	public void log(String mail, String pass)
	{	
		WebElement email = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[formcontrolname='email']")));
	    email.sendKeys(mail);
	    lpass.sendKeys(pass);
	    
	}	
		
	public void login() throws InterruptedException, IOException
	{
		wait.until(ExpectedConditions.elementToBeClickable(lbtn));
		lbtn.click();
	}
}
