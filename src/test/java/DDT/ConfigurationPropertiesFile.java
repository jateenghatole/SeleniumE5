package DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.Test;


public class ConfigurationPropertiesFile {

	public static WebDriver driver=null;
	@Test
	public void main() throws IOException {
		
		Properties prop= new Properties();
		FileInputStream fis =new FileInputStream(".\\src\\test\\resources\\Configuration.properties");
		prop.load(fis);
		String browser = prop.getProperty("browser");
		String url = prop.getProperty("url");
		String username = prop.getProperty("username");
		String password = prop.getProperty("password");
		System.out.println(browser);
		System.out.println(url);
		System.out.println(username);		
		System.out.println(password);
		
		if (browser.equalsIgnoreCase("Chrome")) {
			driver=new ChromeDriver();
		}
		else if (browser.equalsIgnoreCase("Firefox")) {
			driver=new FirefoxDriver();
		}
		else if (browser.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
		} 
		else if (browser.equalsIgnoreCase("safari")) {
			driver=new SafariDriver(); 
		}
		else {
			driver= new ChromeDriver();
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);
		WebElement usernametextfield = driver.findElement(By.name("username"));
		usernametextfield.sendKeys(username);
		WebElement passwordtextfeild = driver.findElement(By.name("password"));
		passwordtextfeild.sendKeys(password);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	}
}
