package pomMain;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import pom.Login;

public class RuningWithPom {
	@Test
public  void main() throws InterruptedException {
	
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Login log =new Login(driver);
		
		//Type 1
//		log.username.sendKeys("Admin");
//		log.password.sendKeys("admin123");
//		log.login_button.click();
//		Thread.sleep(2000);
//		driver.close();
		log.setUsername("Admin");
		log.setPassword("admin123");
		log.setLogin_button();
		Thread.sleep(2000);
		driver.quit();
}
}
