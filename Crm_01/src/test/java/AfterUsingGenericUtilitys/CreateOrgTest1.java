package AfterUsingGenericUtilitys;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import genericUtitlites.ActionUtility;
import genericUtitlites.FileUtility;
import genericUtitlites.JavaUtility;
import genericUtitlites.WebDriverUtilites;
import pomPages.HomePage;
import pomPages.LoginPage;

import pomPages.OrgnaizationPage;

public class CreateOrgTest1 {
	
	@Test
	public void createOrgWithUtilityOne() throws Throwable {
		FileUtility pfd=new FileUtility();
		//read data from properties file 
		String Propath="C:\\\\Users\\\\sdhan\\\\OneDrive\\\\Documents\\\\SeleniumHTMLFiles\\\\Commondata1.properties";
		String BROWSER=pfd.getDataFromPropertyFile(Propath,"Browser");
		String URL=pfd.getDataFromPropertyFile(Propath,"url");
		String USERNAME=pfd.getDataFromPropertyFile(Propath,"Username");
		String PASSWORD=pfd.getDataFromPropertyFile(Propath,"password");
		
		//read data from excel file 
		String ExcelPath="C:\\Users\\sdhan\\OneDrive\\Documents\\orgnames.xlsx";
		JavaUtility ju=new JavaUtility();
		int randomint=ju.randomNumber();
		String orgname=pfd.getDataFromExcelFile(ExcelPath,"org",5,2)+randomint+"";
		
		WebDriverUtilites util=new WebDriverUtilites();
		
		// launch the browser
		WebDriver driver=util.launchTheBrowser(BROWSER);
		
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
		//WebElement targetLink=ntf.getOrglink();
		act.clickElement(ntf.getOrglink());
		
		//click on new organiztion
		OrgnaizationPage orgpage=new OrgnaizationPage(driver);
		act.clickElement(orgpage.getNewOrg());
		orgpage.getAccNameField(orgname);
	
		act.clickElement(orgpage.getSaveOrg());
		
		
		util.visibilityOfElementLocatedExWait("dvHeaderText");
		
		WebElement profile=driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
		
		act.mouseHoverElement(profile);
		act.clickElement(profile);
		WebElement logout=driver.findElement(By.linkText("Sign Out"));
		util.elementToClickableExplicitWait(logout);
		act.clickElement(logout);
		
		util.quitWindow();
		
	
	}
}
