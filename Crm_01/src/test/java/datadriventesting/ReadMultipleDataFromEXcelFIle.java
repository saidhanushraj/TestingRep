package datadriventesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import com.google.common.collect.Table.Cell;

public class ReadMultipleDataFromEXcelFIle {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
			//location of file path
			FileInputStream fis = new FileInputStream("C:\\Users\\sdhan\\OneDrive\\Documents\\orgnames.xlsx");
	
			//open the workbook in read mode
			Workbook wb=WorkbookFactory.create(fis);
				
			//get connect with "org"sheet
			Sheet s=wb.getSheet("org");
			
			//mutiple data of org
			int rowlast=s.getLastRowNum();
			for (int i = 0; i <=rowlast; i++) {
				
				Row	rows=s.getRow(i);
				String coldata=rows.getCell(0).toString();
				String coldata1=rows.getCell(1).toString();
				String coldata2=rows.getCell(2).toString();
				String coldata3=rows.getCell(3).toString();
				
				System.out.println(coldata+"\t"+coldata1+"\t"+coldata2+"\t"+coldata3);
				
			}
			
			wb.close();


	}

}
