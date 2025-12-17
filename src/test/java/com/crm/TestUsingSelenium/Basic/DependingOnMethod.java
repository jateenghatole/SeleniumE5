package com.crm.TestUsingSelenium.Basic;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DependingOnMethod {

	
		 //it is use to set the priority of the executing the method
		@Test(priority = 0,dependsOnMethods = "main3")  // The 'invocationCount=2' is use to invoke the method the number of count it provide   based on the priority
		public void main() {
			System.out.println("i am delete method");
			WebDriver driver =new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get("https://www.chennaisuperkings.com/");
			driver.close();
		}
		@Test()
		public void main2() {
			System.out.println("i am create account");
			WebDriver driver =new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get("https://www.mumbaiindians.com/");
			driver.close();
		}
		@Test(priority = 1,dependsOnMethods = "main2")
		public void main3() {
			System.out.println("i am login");
			WebDriver driver =new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get("https://www.royalchallengers.com/");
			driver.close();
		}
	

}
