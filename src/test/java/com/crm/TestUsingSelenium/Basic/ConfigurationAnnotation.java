package com.crm.TestUsingSelenium.Basic;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ConfigurationAnnotation {
	
	@BeforeSuite
	public void beforeSuite() {
		System.out.println("Before Suite");
	}
	
	@BeforeTest
	public void beforeTest() {
		System.out.println("BEfore Test");
	}
	
	@BeforeClass
	public void beforeClass() {
		System.out.println("Before Class");
	}
	
	@BeforeMethod
	public void beforeMethod() {
		
		System.out.println("Before Method");
	
	}
	/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	
	@Test
	public void main1() {
		System.out.println("  ");
		System.out.println("Test Main");
		System.out.println("  ");
	}
	
	/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	
	
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	//This is executing the Before Method and After Method 2 Times
@Test 
public void main2() {
	System.out.println("  ");
	System.out.println("Test Main 2");
	System.out.println("  ");
}

/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	
	@AfterMethod
	public void afterMethod()
	{
		System.out.println("After Method");
	}	
	@AfterTest
	public void afterTest() {
		System.out.println("After Test");
	}
	@AfterClass
	public void afterClass() {
		System.out.println("After Class");
	}
	
	@AfterSuite
	public void  afterSuite() {
		System.out.println("After Suite");
	}

}
