package test;

import org.testng.annotations.Test;
import org.testng.annotations.Test;

import base.baseclass;
import page.registrationPage;

public class registrationTest extends baseclass {
	
	@Test
	public void test()
	{
		registrationPage ob = new registrationPage(driver);
		
		ob.log();
		
		ob.regbtn();
	}
	
}
