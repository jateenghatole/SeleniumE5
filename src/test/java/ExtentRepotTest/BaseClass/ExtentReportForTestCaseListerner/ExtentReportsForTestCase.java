package ExtentRepotTest.BaseClass.ExtentReportForTestCaseListerner;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import ExtentRepotTest.BaseClass.LoginBase;


public class ExtentReportsForTestCase extends LoginBase implements ITestListener {
	
	public static ExtentSparkReporter spark = null;
	public static ExtentReports report = null;
	public static ExtentTest test=null;
	@Override
	public void onTestStart(ITestResult result) {
		String name= result.getMethod().getMethodName();
		Reporter.log(name+" is onStart",true);
		test=report.createTest(name);
	}
	@Override
	public void onTestSuccess(ITestResult result) {
		String name= result.getMethod().getMethodName();
		Reporter.log(name+" is onTestSuccess",true);
	}
	@Override
	public void onTestFailure(ITestResult result) {
		String date = LocalDateTime.now().toString().replace(":","-");
		String name= result.getMethod().getMethodName();
		String DynamicName= date+name;
		try
		{
			Thread.sleep(2000);
		}
		catch(InterruptedException e)
		{
			e.printStackTrace();
		}
		Reporter.log(name+" is onTestFailure",true);
		TakesScreenshot ts =(TakesScreenshot) driver;
		File from= ts.getScreenshotAs(OutputType.FILE);
		File to = new File(".\\src\\test\\resources\\ScreenShot"+DynamicName+".png");
		try {
			FileHandler.copy(from, to);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	@Override
	public void onTestSkipped(ITestResult result) {
		String name= result.getMethod().getMethodName();
		Reporter.log(name+" is onTestSkipped",true);
	}
	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		String name= result.getMethod().getMethodName();
		Reporter.log(name+" is onTestFailedWithinSuccessPercentage",true);
	}
	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		String name= result.getMethod().getMethodName();
		Reporter.log(name+" is onTestFailedWithTimeout",true);
	}
	@Override
	public void onStart(ITestContext context) {
		//ExtentSparkReporter
				spark =new ExtentSparkReporter(".\\src\\test\\resources\\Reports\\sample1.html");
				//Configure
				spark.config().setDocumentTitle("OrangeHRM");
				spark.config().setReportName("ManiKandan");
				spark.config().setTheme(Theme.DARK);
				//ExtentReport
				ExtentReports report =new ExtentReports();
				//set system configuration
				report.setSystemInfo("System Brand", "Dell Inspiron 3501");
				report.setSystemInfo("OS", "Windows-10");
				report.setSystemInfo("Browser", "Chrome -111");
				//ATTACH SAPRK TO REPORT
				report.attachReporter(spark);
	}
	@Override
	public void onFinish(ITestContext context) {
		Reporter.log("onFinish",true);
		report.flush();
	}
	
	
	
	
	

}