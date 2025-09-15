package page;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class checkoutPage {
	
	WebDriver driver;
	WebDriverWait wait;
	
	@FindBy(xpath = "//app-login//button")
	WebElement precheck;
	
	@FindBy(xpath = "//*[@id=\"state\"]")
	WebElement state;
	
	@FindBy(xpath = "//*[@id=\"postal_code\"]")
	WebElement postal;
	
	@FindBy(xpath = "//app-address//div[@class='card-body']")
	WebElement poscheck;
	
	@FindBy(xpath = "//*[@id=\"payment-method\"]")
	WebElement payment;
	
	@FindBy(xpath = "//app-payment//div[@class='card-body']")
	WebElement confirm;
	
	@FindBy(xpath = "//*[@id=\"navbarSupportedContent\"]/ul/li[5]/a")
	WebElement addcart;
	
	@FindBy(xpath = "/html/body/app-root/div/app-checkout/aw-wizard/div/aw-wizard-step[1]/app-cart/div/div/button")
	WebElement checkout;
	
	
	public checkoutPage(WebDriver driver) 
	{
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}
	
	public void checkout() throws InterruptedException, IOException
	{
		wait.until(ExpectedConditions.elementToBeClickable(addcart));
		addcart.click();
		
		wait.until(ExpectedConditions.elementToBeClickable(checkout));
		checkout.click();
		
	    wait.until(ExpectedConditions.elementToBeClickable(precheck));
	    precheck.click();
	    
	    Thread.sleep(3000);
	    state.sendKeys("buckland");
	    postal.sendKeys("YO1 AYB");
	    wait.until(ExpectedConditions.elementToBeClickable(poscheck));
	    poscheck.click();
	    
	    Select pay = new Select(payment);
	    pay.selectByValue("cash-on-delivery");
	    
	    wait.until(ExpectedConditions.elementToBeClickable(confirm));
	    confirm.click();
	    
	    Thread.sleep(3000);
	    File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	    FileHandler.copy(src, new File("./screenshot/payment.png"));
	}
	
}
