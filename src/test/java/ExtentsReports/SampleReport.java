package ExtentsReports;

import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class SampleReport {
@Test
	public void login() 
	{
		//ExtentSparkReporter
		ExtentSparkReporter spark =new ExtentSparkReporter(".\\src\\test\\resources\\Reports\\sample.html");
		//Configure
		spark.config().setDocumentTitle("OrangeHRM");
		spark.config().setReportName("ManiKandan");
		spark.config().setTheme(Theme.STANDARD);
		//ExtentReport
		ExtentReports report =new ExtentReports();
		//set system configuration
		report.setSystemInfo("System Brand", "HP Pavllion");
		report.setSystemInfo("OS", "Windows-11");
		report.setSystemInfo("Browser", "Chrome -111");
		//ATTACH SAPRK TO REPORT
		report.attachReporter(spark);
		ExtentTest test = report.createTest("Login");
		System.out.println("Login TestCase");
		
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		WebElement username = driver.findElement(By.name("username"));
		assertTrue(username.isEnabled());
		test.log(Status.INFO, "userField is enabled");
		
		//Push All the details
		report.flush();
	}
}
