package com.crm.TestUsingSelenium.Basic.assertion;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotEquals;

import org.testng.annotations.Test;

public class HardAssertMethod {
	
	//ASSERT.EQUALS()
	
	@Test (priority = 0)
	public static void main() {
		
		String expected_data="mani";
		
		String actual_data="mani";
		
		assertEquals(expected_data, actual_data,"Test Case fail");
		System.out.println("testcase pass");
		System.out.println("next step");
		System.out.println("click");
		System.out.println("close");
	}
	
	// IN THIS TESTCASE WILL FAIL BECAUSE IT IS NOT MATCHING AND THROW THE ASSERT EXCEPTION
	@Test(priority = 1)
	public static void mainWrong() {
		
		String expected_data="mani";
		
		String actual_data="moni";
		
		assertEquals(expected_data, actual_data,"Test Case fail");
		System.out.println("testcase pass");
		System.out.println("next step");
		System.out.println("click");
		System.out.println("close");
	}
//	###################################################################################################################################################################
	
	// ASSERT.NOTEQUALS()
	@Test
	public static void main3() {
		String expected="jateen";
		String actual="jay";
		assertNotEquals(expected,actual,"Data is not match and test case is pass");
		System.out.println(" ");
		System.out.println("test case is passs data not match");
	}

}
