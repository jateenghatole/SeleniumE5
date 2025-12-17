package DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class GettingDataFromEXCLE {
	@Test
public void main() throws EncryptedDocumentException, IOException {
	FileInputStream fis =new FileInputStream(".\\src\\test\\resources\\Selenium.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
	Sheet sh =wb.getSheet("login");
	String data1 = sh.getRow(0).getCell(0).toString();
	String data2 = sh.getRow(0).getCell(0).toString();
	String data3 = sh.getRow(0).getCell(0).toString();
	String data4 = sh.getRow(0).getCell(0).toString();
	String data5 = sh.getRow(0).getCell(0).toString();
	System.out.println(data1);
	System.out.println(data2);
	System.out.println(data3);
	System.out.println(data4);
	System.out.println(data5);
	
}
}
