package datadriventesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

import pomPages.LoginPage;

public class CreateOrgTest {

	//public static void main(String[] args) throws Exception {
		
	 @Test 
	 public void createOrgTest(XmlTest test) throws Throwable {
		 
		/*
		 * //(1)location of file path of propertie file FileInputStream fis = new
		 * FileInputStream(
		 * "C:\\Users\\sdhan\\OneDrive\\Documents\\SeleniumHTMLFiles\\Commondata1.properties"
		 * );
		 * 
		 * 
		 * //object to access propertie file Properties pobj=new Properties();
		 * pobj.load(fis);
		 * 
		 * //read data from propeetie file String BROWSER=pobj.getProperty("Browser");
		 * String URL=pobj.getProperty("url"); String
		 * USERNAME=pobj.getProperty("Username"); String
		 * PASSWORD=pobj.getProperty("password"); //String
		 * EMAIL=pobj.getProperty("email");
		 */

		
		
		  //(2)reading data from runtime from command prompt
//		 String BROWSER=System.getProperty("browser"); 
//		 String URL=System.getProperty("url"); 
//		 String USERNAME=System.getProperty("username"); 
//		 String PASSWORD=System.getProperty("password");
		 		 

		
//		  //(3)reading commonData(propertie file) from json parse json physical fileinto java object using jsonparser class 
//		  JSONParser parser=new JSONParser();
//		  //FileReader fis=new FileReader("C:\\Users\\sdhan\\OneDrive\\Documents\\SeleniumHTMLFiles\\commonDATA.json");
//		  Object obj=parser.parse(new FileReader("C:\\Users\\sdhan\\OneDrive\\Documents\\SeleniumHTMLFiles\\commonDATA.json"));
//		  
//		  //convert object java into JSONObject using dowcasting 
//		  JSONObject map=(JSONObject)obj;
//		  
//		  //reading the key using JsonObject 
//		  String BROWSER=map.get("browser").toString(); 
//		  String URL=map.get("url").toString(); 
//		  String USERNAME=map.get("username").toString(); 
//		  String PASSWORD=map.get("password").toString();
		 
		 //(4) reading commondata from testng.xml
		 String BROWSER=test.getParameter("browser"); 
		 String URL=test.getParameter("url");
		 String USERNAME= test.getParameter("username");
		 String PASSWORD=test.getParameter("password");
		 
		
		// location of file path of excel
		FileInputStream fis1 = new FileInputStream("C:\\Users\\sdhan\\OneDrive\\Documents\\orgnames.xlsx");

		// open the workbook in read mode(apachi-poi)
		Workbook wb = WorkbookFactory.create(fis1);

		// get connect with "org"sheet
		Sheet sh = wb.getSheet("org");

		Row row = sh.getRow(5);

		// adding random to the excel orgname in last index
		Random random = new Random();

		int randomInt = random.nextInt(1000);// 1000 is limit

		// reading orgname from excel
		String orgname = row.getCell(2).toString() + randomInt + "";

		wb.close();
		fis1.close();

		// launch the browser
		WebDriver driver = null;

		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("Edge")) {
			driver = new EdgeDriver();
		} else if (BROWSER.equals("FireFox")) {
			driver = new FirefoxDriver();
		} else {
			driver = new ChromeDriver();
		}

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get(URL);

		//by using pom for loginpage
		LoginPage lp=new LoginPage(driver);
		lp.loginPage(USERNAME, PASSWORD);
		
		// naviagte to organization module
		driver.findElement(By.linkText("Organizations")).click();

		// click on "create organization"
		driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();

		// enter all the deatils and create new organization by clicking save
		driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(orgname);
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

		// logout of the appln by mouseactions

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("dvHeaderText")));

		// Hover over the user icon
		Actions act = new Actions(driver);
		act.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();

		// Wait for Sign Out to become clickable, then click
		wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Sign Out"))).click();

		// driver.findElement(By.linkText("Sign Out")).click();

		driver.quit();
					
	}

}
