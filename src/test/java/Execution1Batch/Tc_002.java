package Execution1Batch;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Tc_002 {
	@Test(groups = "integration")
	public void tc_003() {
		Reporter.log("i am admin tc_003",true);
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.amazon.in/ref=nav_logo");
		driver.quit();
	}
	@Test(groups = "integration")
	public void tc_004() {
		Reporter.log("i am admin tc_004",true);
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.amazon.in/ref=nav_logo");
		driver.quit();

	}
}
