package com.crm.TestUsingSelenium.Basic;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ThreadPoolSize {

	 //it is use to set the priority of the executing the method
	// The 'invocationCount=2' is use to invoke the method the number of count it provide   based on the priority
		@Test(priority = 2, invocationCount = 2,threadPoolSize = 2)  /*threadPoolSize it is use for reduce the executing time it can launch the multiple 
		                                                                execution at the same time*/
		public void main() {                                           /* if the invocation count is 4 and threadPoolSize is 2 it will open the two window at a 
		                                                                    time and after that the two window simulatenouly*/
			WebDriver driver =new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get("https://www.chennaisuperkings.com/");
			driver.close();
		}
		@Test(priority = 1,invocationCount = 3,threadPoolSize = 2)
		public void main2() {
			WebDriver driver =new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get("https://www.mumbaiindians.com/");
			driver.close();
		}
		@Test(priority = 0,invocationCount = 4,threadPoolSize = 2)
		public void main3() {
			WebDriver driver =new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get("https://www.royalchallengers.com/");
			driver.close();
		}
}
