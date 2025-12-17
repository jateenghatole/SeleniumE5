package Execution2Batch;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Tc_04 {
	@Test(groups = "integration")
	public void tc_007() {
		Reporter.log("i am admin tc_007",true);
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.amazon.in/ref=nav_logo");
		driver.quit();
	}
	@Test(groups = "integration")
	public void tc_008() {
		Reporter.log("i am admin tc_008",true);
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.amazon.in/ref=nav_logo");
		driver.quit();

	}
	
}
