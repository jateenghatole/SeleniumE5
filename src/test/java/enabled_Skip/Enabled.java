package enabled_Skip;



import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Enabled {

	@Test(enabled = false)
	public void main() {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.chennaisuperkings.com/");
		Reporter.log("chennai",true);
		driver.quit();
	}
	@Test(enabled = true)   // if we enabled as true it will NOT SKIP the execution
	
	//OR IF WE ENABLED AS "FALSE" THEN IT WILL SKIP THE METHOD
	public void main2() {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.mumbaiindians.com/");
		Reporter.log("mumbai",true);
		driver.quit();
	}
	@Test()
	public void main3() {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.royalchallengers.com/");
		Reporter.log("royal",true);
		driver.quit();
	}
}

