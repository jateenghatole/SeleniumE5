package ExtentRepotTest.BaseClass.ExtentReportForTestCase.Sample;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import ExtentRepotTest.BaseClass.LoginBase;



public class Smaple extends LoginBase{
	
	@Test
	public void tc_001()
	{
		WebElement username = driver.findElement(By.name("username"));
		assertTrue(username.isEnabled());
	}
	
	@Test
	public void tc_002()
	{
		String name="Admin";
		WebElement username= driver.findElement(By.name("username"));
		username.sendKeys(name);
		assertEquals(username.getAttribute("value"), name);
	}
	
	@Test
	public void tc_003()
	{
		WebElement username =driver.findElement(By.name("password"));
		assertTrue(username.isEnabled());
	}

	
}
