package assignment_InCLass;

import static org.testng.Assert.assertEquals;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class AutomationDemoSiteRegistration {

	@Test
	public void main() throws InterruptedException {
		
		String url="https://demo.automationtesting.in/Register.html";
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);
		String actual = driver.getCurrentUrl();
		assertEquals(url,actual,"site is not loaded");
		
		driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys("Jateen");
		driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys("Ghatole");
		driver.findElement(By.cssSelector("[ng-model='Adress']")).sendKeys("Nagpur");
		driver.findElement(By.cssSelector("[ng-model='EmailAdress']")).sendKeys("jatin@gmail.com");
		driver.findElement(By.cssSelector("[ng-model='Phone']")).sendKeys("jatin@gmail.com");
		driver.findElement(By.xpath("//input[@value=\"Male\"]")).click(); 	
		driver.findElement(By.id("checkbox2")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("msdd")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[text()='Hindi']")).click();
		Thread.sleep(1000);

//		WebElement skill = driver.findElement(By.id("Skills"));
//		Select sel=new Select(skill);
//		sel.selectByValue("Java");
//		WebElement countries = driver.findElement(By.id("select2-country-container"));
//		Thread.sleep(2000);
//		Select sel2=new Select(countries);
//		sel2.selectByValue("India");
//		Thread.sleep(2000);
		
		driver.quit();
		
	}
}
