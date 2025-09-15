package test;

import java.io.IOException;
import java.time.Duration;

import org.testng.annotations.Test;

import base.baseclass;
import page.loginPage;
import utilitie.utilities;

public class loginTest extends baseclass {
	
	@Test
	public void test() throws IOException, InterruptedException
	{
		loginPage ob = new loginPage(driver);
		
		ob.signin();
		//ob.log("customer2@practicesoftwaretesting.com", "welcome01");
		//ob.login();
		
		String xl = "C:\\Users\\Adithyan S K\\Desktop\\Selenium Automation\\Book2.xlsx";
		String Sheet ="Sheet1";
		int rowCount = utilities.getRowCount(xl, Sheet);
		System.out.println(rowCount);
		
		for(int i = 0; i <= rowCount; i++)
		{
			int cellCount = utilities.getCellCount(xl, Sheet, rowCount);
			System.out.println("cell count: " + cellCount);
			for(int j = 0; j < cellCount; j+=2)
			{
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
				String mail = utilities.getCellValue(xl, Sheet, i, j);
				System.out.println("user name = " + mail);
				
				String pass = utilities.getCellValue(xl, Sheet, i, j + 1);
				System.out.println("password = " + pass);
				
				ob.log(mail, pass);
				ob.login();
				
				Thread.sleep(2000);
				if(driver.getCurrentUrl().equals("https://practicesoftwaretesting.com/account"))
				{
					System.out.println("logged in suucessfully");
				}
				else
				{
					driver.get("https://practicesoftwaretesting.com/auth/login");
				}
			}
		}
	
	}
}
