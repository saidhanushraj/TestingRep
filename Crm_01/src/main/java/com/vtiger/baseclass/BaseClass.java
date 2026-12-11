package com.vtiger.baseclass;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import genericUtitlites.DataBaseUtility;
import genericUtitlites.FileUtility;
import genericUtitlites.UtilityClassObject;
import genericUtitlites.WebDriverUtilites;
import pomPages.HomePage;
import pomPages.LoginPage;

public class BaseClass {
	
	 public DataBaseUtility dlib = new DataBaseUtility();
	 public FileUtility fis=new FileUtility();
	 public WebDriverUtilites wblib=new WebDriverUtilites();
	 UtilityClassObject utilCobj=new UtilityClassObject();
	 //public WebDriver driver=null;
	
	   
		@BeforeSuite(alwaysRun = true)
		public void configBS() throws Throwable {
			dlib.createToDatabase("jdbc:mysql://localhost:3306/mydb","root","root");
			System.out.println("===connected to database===");
		}
		
		@Parameters("BROWSER")
		@BeforeClass(alwaysRun = true)
		public void configBC(@Optional String BROWSER) throws Throwable {
			String path="C:\\Users\\sdhan\\git\\CRMProject\\Crm_01\\src\\main\\resources\\commondata.properties";
			if(BROWSER ==null || BROWSER.isEmpty()) {
			BROWSER=fis.getDataFromPropertyFile(path, "browser");
			}
			String URL=fis.getDataFromPropertyFile(path, "url");
			wblib.launchTheBrowser(BROWSER);
			System.out.println("===launched the browser===");
			wblib.maximizeTheWindow();
			wblib.navigateToAppln(URL);
		
		}
		
		@BeforeMethod(alwaysRun = true)
		public void configBM() throws Throwable {
			String path="C:\\Users\\sdhan\\git\\CRMProject\\Crm_01\\src\\main\\resources\\commondata.properties";
			String USERNAME=fis.getDataFromPropertyFile(path, "username");
			String PASSWORD=fis.getDataFromPropertyFile(path, "password");
			LoginPage lp=new LoginPage(utilCobj.getDriver());
			lp.loginPage(USERNAME, PASSWORD);
		}
		
		@AfterMethod(alwaysRun = true)
		public void configAM() {
			HomePage hp=new HomePage(utilCobj.getDriver());
			hp.logoutApp(utilCobj.getDriver());
			System.out.println("====logged out====");
		}
		

		@AfterClass(alwaysRun = true)
		public void configAclass() {
			wblib.quitWindow();
			System.out.println("====Browser closed====");
		}
		

		@AfterSuite(alwaysRun = true)
		public void configAS() throws Throwable {
			dlib.closeConnection();
		}
	

}
