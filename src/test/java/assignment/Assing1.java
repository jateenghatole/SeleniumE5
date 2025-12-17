package assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Assing1 {
	@Test(priority = 1)
	public static void main1() throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		WebElement applyLeave = driver.findElement(By.xpath("//button[@title='Apply Leave']"));
		
		if (applyLeave.isDisplayed()) {
			System.out.println("It is displayed");
		}
		else {
			driver.close();
			throw new Exception("Apply button is not there Failed");
		}
		
		driver.findElement(By.className("oxd-userdropdown-name")).click();
		driver.findElement(By.className("oxd-userdropdown-link")).click();
		driver.quit();
	}
	@Test(priority = 2)
	public static void main2() throws Exception {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		driver.findElement(By.xpath("//input[@placeholder='Search']")).sendKeys("admin");
		WebElement admin = driver.findElement(By.xpath("//span[text()='Admin']"));
		if (admin.isDisplayed()) {
			System.out.println("Admin is diaplay");
		}
		else {
			System.out.println("It is not diaplay");
			throw new Exception("Apply button is serach and not displayed there Failed");
		}
		
		driver.findElement(By.className("oxd-userdropdown-name")).click();
		driver.findElement(By.className("oxd-userdropdown-link")).click();
		driver.quit();
	}
	@Test(priority = 3)
	public static void main3() throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		WebElement applyLeave = driver.findElement(By.xpath("//button[@title='Apply Leave']"));
		if (applyLeave.isEnabled()) {
			applyLeave.click();
			Thread.sleep(2000);
			System.out.println("apply leave is enable");
			
		}
		else {
			driver.close();
			throw new Exception("Apply button is not Enabled there Failed");
		}
		driver.findElement(By.className("oxd-userdropdown-name")).click();
		Thread.sleep(2000);
		driver.findElement(By.className("oxd-userdropdown-link")).click();
		Thread.sleep(2000);
		driver.quit();
	}

}
