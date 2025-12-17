package DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ReadFromExcleNested {
	@Test
public void main() throws EncryptedDocumentException, IOException {
	FileInputStream fis =new FileInputStream(".\\src\\test\\resources\\Selenium.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
	Sheet sh =wb.getSheet("login");
	
	for(int i=0;i<5;i++) {
		for (int j = 0; j < 2; j++) {
			String data1 = sh.getRow(i).getCell(j).toString();
			System.out.println(data1);
		}
	}
	
}
}
