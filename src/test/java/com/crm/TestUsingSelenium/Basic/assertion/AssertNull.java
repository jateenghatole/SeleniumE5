package com.crm.TestUsingSelenium.Basic.assertion;

import static org.testng.Assert.assertNull;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class AssertNull {
	@Test
public void main() {
	
		ChromeDriver driver=null;
		assertNull(driver,"Driver contain data");
		Reporter.log("driver contains null",true);
		String a=null;
		assertNull(a,"variable contains value");
		Reporter.log("null is there",true);
//		int b;
//		short c=20;
//		assertNull(b,"int have data");
//		Reporter.log("b has value",true);
		
		
		
		
//	ChromeDriver driver=new ChromeDriver();     // if the there is no null value then error will be thrown as [driver contains value] 
//	assertNull(driver,"Driver contain data");
//	Reporter.log("driver contains null",true);
//	String a=null;
//	assertNull(a,"variable null");
//	Reporter.log("null is there",true);  // if we not pass the true in this i will not print the null is not there
}
}
