package com.crm.TestUsingSelenium.Basic.assertion;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OrangeHrmLoginBasic {
public static void main(String[] args) throws InterruptedException {
	
	String expected_url="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	String actual_url = driver.getCurrentUrl();
	if (expected_url.equals(actual_url)) {
		System.out.println("i am in login page");
		WebElement username = driver.findElement(By.xpath("//input[@name='username']"));
		username.sendKeys("Admin");
		WebElement password = driver.findElement(By.xpath("//input[@name='username']"));
		password.sendKeys("admin123");
		driver.findElement(By.cssSelector("button[type='submit']")).click();
		Thread.sleep(2000);
		String expected_login="https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
		String actual_login=driver.getCurrentUrl();
		if (expected_login.equals(actual_login)) {
			System.out.println("Login is succes");
		}
		else {
			System.out.println("login is fail");
		}
	}
	else {
		System.out.println("Page is not Load");
	}
}
}
