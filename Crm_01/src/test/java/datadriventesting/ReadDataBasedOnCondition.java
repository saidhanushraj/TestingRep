package datadriventesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataBasedOnCondition {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		//location of file path
		FileInputStream fis = new FileInputStream("C:\\Users\\sdhan\\OneDrive\\Documents\\orgnames.xlsx");

		//open the workbook in read mode
		Workbook wb=WorkbookFactory.create(fis);
			
		//get connect with "org"sheet
		Sheet sh=wb.getSheet("org2");
		
		//mutiple data of org
		int rowlast=sh.getLastRowNum();
		
		String exceptedId="tc_01";
		Boolean flag=false;
		String data1 = "";
		String data2="";
		String data3="";
		
		for (int i = 0; i <=rowlast; i++) {
			try {
				String data=sh.getRow(i).getCell(0).toString();
				//here we give condition to get the data that matches
				if(data.equals(exceptedId))
				{
					flag=true;
					data1=sh.getRow(i).getCell(1).toString();
					data2=sh.getRow(i).getCell(2).toString();
					data3=sh.getRow(i).getCell(3).toString();
				}
			}
			catch (Exception e) {
				
			}
		}
				
		if(flag==true)
		{
			System.out.println(data1);
			System.out.println(data2);
			System.out.println(data3);
		}
		else
		{
			System.out.println(exceptedId+" data is not available");
		}
		
		wb.close();

	}

}
