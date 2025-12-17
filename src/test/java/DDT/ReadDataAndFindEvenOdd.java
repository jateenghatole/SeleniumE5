package DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ReadDataAndFindEvenOdd {
	@Test
public void main() throws EncryptedDocumentException, IOException {
	
	FileInputStream ifs =new FileInputStream(".\\src\\test\\resources\\Selenium.xlsx");
	Workbook wb= WorkbookFactory.create(ifs);
	Sheet sh=wb.getSheet("oddEven");
	
	int row = sh.getPhysicalNumberOfRows();
	int col = sh.getRow(0).getPhysicalNumberOfCells();
	
	for (int i = 0; i < row; i++) {
		for (int j = 0; j < col; j++) {
			String data = sh.getRow(i).getCell(j).toString();
			
			double num1 = Double.valueOf(data);
			int num=(int)num1;
			if (num%2==0) {
				System.out.println(num+"is even");
			}
			else if (num%2==1) {
				System.out.println(num+"is odd");
			}
		}
		
	}
}
}
