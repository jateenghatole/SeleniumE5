package Execution2Batch;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Tc_003 {
	@Test(groups = "smoke")
	public void tc_005() {
		Reporter.log("i am admin tc_005",true);
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.amazon.in/ref=nav_logo");
		driver.quit();
	}
	@Test(groups = "smoke")
	public void tc_006() {
		Reporter.log("i am admin tc_006",true);
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.amazon.in/ref=nav_logo");
		driver.quit();

	}
}
