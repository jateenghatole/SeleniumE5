package parametersFromXML;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class ReadFromXml {
	
	@Test
	@Parameters({"url","username","password"})
public void readXml(String url,String username,String password) 
{

	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	driver.get(url);
	WebElement use = driver.findElement(By.xpath("//input[@name=\"username\"]"));
	use.sendKeys(username);
	WebElement pass = driver.findElement(By.xpath("//input[@name=\"password\"]"));
	pass.sendKeys(password);
	driver.quit();

}
}
