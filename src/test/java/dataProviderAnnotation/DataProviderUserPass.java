package dataProviderAnnotation;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderUserPass {
	
	@DataProvider(name = "sender")
	public Object[][] provider() throws EncryptedDocumentException, IOException{
		FileInputStream fis = new FileInputStream(".//src//test//resources//LoginSelenium.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1");
		int row =sh.getPhysicalNumberOfRows();
		int col =sh.getRow(0).getPhysicalNumberOfCells();
		
		Object[][] obj=new Object[row][col];
		for (int i = 0; i <row; i++) {
			for (int j = 0; j < col; j++) {
				obj[i][j]=sh.getRow(i).getCell(j).toString();
			}
		}
		return obj;
		
	}
	
	
	@Test(dataProvider = "sender")
public void main(String user,String password) throws InterruptedException 
	{
		WebDriver drivers= new ChromeDriver();
		drivers.manage().window().maximize();
	drivers.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		drivers.get("https://demowebshop.tricentis.com/");
		drivers.findElement(By.className("ico-login")).click();
		drivers.findElement(By.id("Email")).sendKeys(user);
		drivers.findElement(By.id("Password")).sendKeys(password);
		drivers.findElement(By.cssSelector(".button-1.login-button")).click();
		Thread.sleep(2000);
		drivers.close();
		
	
	}
}
