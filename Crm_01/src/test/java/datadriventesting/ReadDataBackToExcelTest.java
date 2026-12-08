package datadriventesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import com.microsoft.schemas.office.visio.x2012.main.CellType;
import com.microsoft.schemas.office.visio.x2012.main.impl.CellTypeImpl;

public class ReadDataBackToExcelTest {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		//location of file path
		FileInputStream fis = new FileInputStream("C:\\Users\\sdhan\\OneDrive\\Documents\\orgnames.xlsx");

		//open the workbook in read mode
		Workbook wb=WorkbookFactory.create(fis);
					
		//get connect with "org"sheet
		Sheet sh=wb.getSheet("org3");
		
		Row row=sh.getRow(1);
		
		Cell cel=row.createCell(4);

		cel.setCellValue("pass");// Sets the value and automatically sets type to STRING
		
		FileOutputStream fos=new FileOutputStream("C:\\Users\\sdhan\\OneDrive\\Documents\\orgnames.xlsx");
		
		wb.write(fos);
		
		wb.close();
		
		System.out.println("====executed===");
		
		

	}

}
