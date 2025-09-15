package test;

import java.io.IOException;

import org.testng.annotations.Test;

import base.baseclass;
import page.addProductPage;

public class addProductTest extends baseclass{
	
	@Test
	public void test() throws InterruptedException, IOException
	{
		addProductPage ob = new addProductPage(driver);
		
		ob.addProduct();
		
		ob.addproduct2("Pliers");
	}
	
}
