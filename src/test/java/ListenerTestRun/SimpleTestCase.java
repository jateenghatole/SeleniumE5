package ListenerTestRun;

import static org.testng.Assert.assertEquals;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import baseClass.BaseClass1;

@Listeners(listerner.Simple.class)
public class SimpleTestCase extends BaseClass1{

	@Test(priority = 0)
	public void main() 
	{
		assertEquals("java", "java","it is not same");
		Reporter.log("main its is same",true);
	}
	
	@Test(priority = 1)
	public void main2() 
	{
		assertEquals("holi", "poli","it is not same");
		Reporter.log("main2 its is same",true);
	}

	@Test(priority = 2 ,dependsOnMethods = "main2")
	public void main3() 
	{
		assertEquals("jdli", "kali","it is not same");
		Reporter.log("main2 its is same",true);
	}
}
