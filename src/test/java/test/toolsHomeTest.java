package test;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.baseclass;
import page.toolsHomePage;

public class toolsHomeTest extends baseclass {
	
	@Test
	public void test() throws InterruptedException, IOException
	{
		toolsHomePage ob = new toolsHomePage(driver);
		
		String source = ob.getPageSource();
		Assert.assertTrue(source.contains("Toolshop"),"Title not found in page source!");
		
		ob.home();
		
		ob.checkBrokenLinks();
	}
	
}
