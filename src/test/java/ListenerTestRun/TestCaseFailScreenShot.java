package ListenerTestRun;

import static org.testng.Assert.assertEquals;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import baseClass.BaseClass1;

@Listeners(listerner.FailTestCaseScreenShot.class)
public class TestCaseFailScreenShot extends BaseClass1{
@Test
	public void assignLeave() throws InterruptedException 
	{
		String actual_url = driver.getCurrentUrl();
		assertEquals(actual_url, "https://opensource-demo.orangehrmlive.com/web/index.php/leave/assignLeave","Not In");
		Reporter.log("Successfully enter into assign leave page",true);
		Thread.sleep(2000);
	}
}
