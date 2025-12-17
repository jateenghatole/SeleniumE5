package com.crm.TestUsingSelenium.Basic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


public class OragneHRM {
	@Test
	public void tc_001() throws Exception {
		String userNamegive="Admin";
		String password="admin123";
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	
		WebElement userName = driver.findElement(By.name("username"));
		userName.sendKeys(userNamegive);

		String currentUsername = userName.getAttribute("value");
		
		if (userNamegive.equals(currentUsername)) {
			System.out.println("Data pass Successfully and test case is pass");
		}
		else
		{
			driver.close();
			throw new Exception("Data is not passed  in the userTextfeild testcase fail");
		}
		driver.close();
	}
	
	
	@Test
	public void tc_002() throws Exception {
		String password="admin123";
		String userNamegive="Admin";
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	
		WebElement userName = driver.findElement(By.name("username"));
		userName.sendKeys(userNamegive);

		String currentUsername = userName.getAttribute("value");
		
		if (userNamegive.equals(currentUsername)) {
			System.out.println("Data pass Successfully and test case is pass");
		}
		else
		{
			driver.close();
			throw new Exception("Data is not passed  in the userTextfeild testcase fail");
		}
		driver.close();
		WebElement passWord = driver.findElement(By.name("password"));
		passWord.sendKeys(password);

		String currentPassword = passWord.getAttribute("value");
		
		if (password.equals(currentPassword)) {
			System.out.println("Data pass Successfully and test case is pass");
		}
		else
		{
			driver.close();
			throw new Exception("Data is not passed  in the passTextfeild testcase fail");
		}
		driver.close();
	}
	
	
	@Test
	public void tc_003() throws Exception {
		String password="admin123";
		String userNamegive="Admin";
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	
		WebElement userName = driver.findElement(By.name("username"));
		userName.sendKeys(userNamegive);

		String currentUsername = userName.getAttribute("value");
		
		driver.findElement(By.cssSelector("button[@type='submit']")).click();
		driver.close();
	}

	
	
	
	
	
	
}
