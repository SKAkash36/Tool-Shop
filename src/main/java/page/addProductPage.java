package page;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import net.bytebuddy.asm.Advice.Enter;

public class addProductPage {
	
	WebDriver driver;
	
	WebDriverWait wait;
	
	@FindBy(xpath = "//*[@id=\"filters\"]/form[2]/div/button[2]")
	WebElement searchBtn;
	
	@FindBy(xpath = "//a[1]//div[@class='card-body']")
	WebElement product1;
	
	@FindBy(xpath = "//*[@id=\"btn-add-to-cart\"]")
	WebElement addproduct;
	
	@FindBy(xpath = "//a[6]//div[@class='card-body']")
	WebElement product2;
	
	@FindBy(xpath = "(//div[@class='card-body'])[4]")
	WebElement plier;
	
	@FindBy(xpath = "//*[@id=\"Layer_1\"]")
	WebElement home;
	
	@FindBy(xpath = "//*[@id=\"filters\"]/fieldset[1]/div[1]/ul/fieldset/div[4]/label/input")
	WebElement checkbox;
	
	@FindBy(xpath = "/html/body/app-root/div/app-overview/div[3]/div[2]/div[1]/a[2]")
	WebElement sdriver;

	public addProductPage(WebDriver driver) 
	{
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		PageFactory.initElements(driver, this);
	}


	public void addProduct() throws InterruptedException, IOException
	{
		wait.until(ExpectedConditions.elementToBeClickable(product1));
		product1.click();
		wait.until(ExpectedConditions.elementToBeClickable(addproduct));
		addproduct.click();
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.toast-message")));
		
		driver.navigate().back();
		
		wait.until(ExpectedConditions.elementToBeClickable(product2));
		product2.click();
		wait.until(ExpectedConditions.elementToBeClickable(addproduct));
		addproduct.click();
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.toast-message")));
		
		driver.navigate().back();
	}
	
	public void addproduct2(String product)
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search-query")));
	    searchBox.clear();
	    searchBox.sendKeys(product);

	    searchBtn.click();

	    WebElement productCard = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='card-body']//h5[contains(text(),'" + product + "')]")));
	    productCard.click();

	    WebElement addBtn = wait.until(ExpectedConditions.elementToBeClickable(addproduct));
	    addBtn.click();
	    
	    home.click();
	}
}

