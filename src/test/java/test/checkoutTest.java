package test;

import java.io.IOException;
import org.testng.annotations.Test;

import base.baseclass;
import page.addProductPage;
import page.checkoutPage;
import page.loginPage;

public class checkoutTest extends baseclass {
	
	@Test
	public void test() throws InterruptedException, IOException
	{	
		
		loginPage lg = new loginPage(driver);
		lg.signin();
		lg.log("customer2@practicesoftwaretesting.com", "welcome01");
		lg.login();
		
		Thread.sleep(4000);
		driver.get(url);
		
		addProductPage po = new addProductPage(driver);
		po.addProduct();
		
		checkoutPage ob = new checkoutPage(driver);
		
		ob.checkout();
		
		
		
	}
	
}
