package datadriventesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromExcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		//location of file path
		FileInputStream fis = new FileInputStream("C:\\Users\\sdhan\\OneDrive\\Documents\\orgnames.xlsx");

		
		//open the workbook in read mode
		Workbook wb=WorkbookFactory.create(fis);
		
		//get connect with "org"sheet
		Sheet s=wb.getSheet("org");
		
		//get connect with 1st row
		Row row=s.getRow(5);
		
		//get connect of 2nd cell and read the date in string
		
		Cell c=row.getCell(2);
		
		Cell c1=row.getCell(3);
		
		String data=c.getStringCellValue();//read data in form of string
		
		String dataOfnousers=c1.getStringCellValue().toString();
		
		System.out.println(dataOfnousers);
		
		System.out.println(data);
		
		wb.close();
		
		
		
		
	}

}
