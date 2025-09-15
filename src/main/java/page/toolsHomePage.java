package page;

import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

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

public class toolsHomePage {
	
	WebDriver driver;
	
	WebDriverWait wait;
	
	@FindBy(xpath = "/html/body/app-root/div/app-overview/div[3]/div[2]/div[1]/a[1]/div[2]")
	WebElement product;
	
	@FindBy(xpath ="//*[@id=\"Layer_1\"]")
	WebElement homep;
	
	@FindBy(tagName = "a")
	List<WebElement> allLink;
	
	public toolsHomePage(WebDriver driver) 
	{
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}


	public String getPageSource()
	{
		return driver.getPageSource();
	}
	
    public void checkBrokenLinks() {
        System.out.println("Checking for broken links...");
        for (WebElement link : allLink) {
            String url = link.getAttribute("href");
            if (url != null && !url.isEmpty()) {
                try {
                    HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
                    conn.setRequestMethod("HEAD");
                    conn.connect();
                    if (conn.getResponseCode() >= 400) {
                        System.out.println("Broken link: " + url);
                    } else {
                        System.out.println("Working link: " + url);
                    }
                } catch (Exception e) {
                    System.out.println("Error checking link: " + url);
                }
            }
        }
        System.out.println("Broken link check completed.");
    }
	
	public void home() throws InterruptedException, IOException
	{	
		
	    wait.until(ExpectedConditions.elementToBeClickable(product));
	    product.click();
	    Thread.sleep(2000);
	    homep.click();
	    
	    File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	    FileHandler.copy(src, new File("./screenshot/src.png"));
	    
	}
}
