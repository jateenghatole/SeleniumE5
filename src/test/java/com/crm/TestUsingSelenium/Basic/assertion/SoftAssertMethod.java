package com.crm.TestUsingSelenium.Basic.assertion;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertMethod {

	@Test
	public void main()
	{
		String program="java";
		String fire="lava";
		SoftAssert sa=new SoftAssert();
		
		sa.assertEquals(program, fire,"failure is happened due to comparison not same");
		System.out.println("going to next step");
		sa.assertAll();   // it will check the all failure not affecting the main functionality
		
	}
}
