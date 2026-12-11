package com.vtiger.testUsingTestNg;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.vtiger.baseclass.BaseClass;
import genericUtitlites.ActionUtility;
import genericUtitlites.JavaUtility;
import genericUtitlites.UtilityClassObject;
import pomPages.HomePage;
import pomPages.OrgnaizationPage;

@Listeners(genericUtitlites.ListenerImplementation.class)
public class createOrgWithNameTest extends BaseClass{
	
	@Test
	public void WithOrgName() throws Throwable 
	{
		//navigate to organization
		UtilityClassObject utilCobj=new UtilityClassObject();
		utilCobj.getTest().log(Status.INFO, "Inside the test script");
		HomePage ntf=new HomePage(utilCobj.getDriver());
		ActionUtility act=new ActionUtility();
		act.ActionUtils(utilCobj.getDriver());
		//WebElement targetLink=ntf.getOrglink();
		act.clickElement(ntf.getOrglink());
				
		//click on new organiztion
		JavaUtility ju=new JavaUtility();
		int randomint=ju.randomNumber();
		String path="C:\\Users\\sdhan\\git\\CRMProject\\Crm_01\\src\\test\\resources\\orgnames.xlsx";
		String orgname=fis.getDataFromExcelFile(path, "org", 4, 2)+randomint+"";
		OrgnaizationPage orgpage=new OrgnaizationPage(utilCobj.getDriver());
		act.clickElement(orgpage.getNewOrg());
		orgpage.getAccNameField(orgname);
			
		act.clickElement(orgpage.getSaveOrg());
		//String actEle=utilCobj.getDriver().findElement(By.id("dtlview_Organization Name")).getText();
		//Assert.assertEquals(actEle, orgname);
	}

}
