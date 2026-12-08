package AfterUsingGenericUtilitys;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.time.Duration;
import java.util.Random;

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
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import genericUtitlites.ActionUtility;
import genericUtitlites.FileUtility;
import genericUtitlites.JavaUtility;
import genericUtitlites.WebDriverUtilites;
import pomPages.HomePage;
import pomPages.LoginPage;

import pomPages.OrgnaizationPage;

public class CreateOrganizationWithIndustryType {

	@Test
	public void orgWithIndustry() throws Throwable{
		
		FileUtility pfd=new FileUtility();
		//read data from properties file 
		String Propath="C:\\\\Users\\\\sdhan\\\\OneDrive\\\\Documents\\\\SeleniumHTMLFiles\\\\Commondata1.properties";
		String BROWSER=pfd.getDataFromPropertyFile(Propath,"browser");
		String URL=pfd.getDataFromPropertyFile(Propath,"url");
		String USERNAME=pfd.getDataFromPropertyFile(Propath,"username");
		String PASSWORD=pfd.getDataFromPropertyFile(Propath,"password");
		
		//read data from excel file 
		String ExcelPath="C:\\Users\\sdhan\\OneDrive\\Documents\\orgnames.xlsx";
		JavaUtility ju=new JavaUtility();
		int randomint=ju.randomNumber();
		String orgname=pfd.getDataFromExcelFile(ExcelPath,"org",5,2)+randomint+"";
		String IndustryName=pfd.getDataFromExcelFile(ExcelPath,"org",5,4);
		String TypeName=pfd.getDataFromExcelFile(ExcelPath,"org",5,5);
		WebDriverUtilites util=new WebDriverUtilites();
		
		// launch the browser
		WebDriver driver=util.launchTheBrowser(BROWSER);
		
		util.implicitWait();
		
		util.maximizeTheWindow();
		
		util.implicitWait();
		
		util.navigateToAppln(URL);
		
		//by using pom for loginpage
		LoginPage lp=new LoginPage(driver);
		lp.loginPage(USERNAME, PASSWORD);
		
		//navigate to organization
		HomePage ntf=new HomePage(driver);
		ActionUtility act=new ActionUtility();
		act.ActionUtils(driver);
		WebElement targetLink=ntf.getOrglink();
		act.clickElement(targetLink);
		
		//click on new organiztion
		OrgnaizationPage orgpage=new OrgnaizationPage(driver);
		WebElement tarNewSy=orgpage.getNewOrg();
		
		act.clickElement(tarNewSy);
		orgpage.getAccNameField(orgname);
		orgpage.getIndustryDD(IndustryName);
		orgpage.getTypeDD(TypeName);
		
		WebElement tarSave=orgpage.getSaveOrg();
		act.clickElement(tarSave);
		
		
		util.quitWindow();
	}

}
