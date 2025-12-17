package DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ReadDataReverse {
	@Test
public void main() throws EncryptedDocumentException, IOException {
	FileInputStream fis= new FileInputStream(".\\src\\test\\resources\\Selenium.xlsx");
	Workbook wb =WorkbookFactory.create(fis);
	Sheet sh = wb.getSheet("Reverse");
	int row = sh.getPhysicalNumberOfRows();
	int col = sh.getRow(0).getPhysicalNumberOfCells();
	
	for (int i = 0; i < row; i++) {
		for (int j = 0; j < col; j++) {
			String data = sh.getRow(i).getCell(j).toString();
			double num = Double.valueOf(data);
			int num1 = (int)num;
			System.out.println(reverse(num1));
			
		}
		
	}
}

public static int reverse(int num) 
{
//	int rev=0;
//	while(num>0){
//		rev=rev*10+num%10;
//		num=num/10;
//	}
	int rev=0;
	for (int i = num; i>0; i=i/10) {
		int rem =i%10;
		rev=rev*10+rem;
	}
	
	return rev;
}
}