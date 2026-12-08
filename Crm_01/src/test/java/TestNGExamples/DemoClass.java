package TestNGExamples;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import genericUtitlites.JavaUtility;

import org.testng.annotations.DataProvider;
	import org.testng.annotations.Test;

	public class DemoClass {
		
	@DataProvider
	public Object[][] getData()
	{
		Object[][] obj=new Object[2][2];
		obj[0][0]="admin";
		obj[0][1]="admin";
		obj[1][0]="root";
		obj[1][1]="root";
		
		return obj;
	}

	@Test(dataProvider = "getData")
	public void readData(String username,String password )
	{
		System.out.println(username+" "+password);
	}
	@Test(priority=2)
	public void secondPri() {
		System.out.println("hello");
	}
	
	@Test(priority=1)
	public void firstPri()
	{
		System.out.println("hi");
	}
	
//	@Test(dependsOnMethods = "firstPri",priority=-3,invocationCount = 2,threadPoolSize = 2)
//	public void createorg() throws Throwable {
//	// launch the browser
//	//WebDriver driver=util.launchTheBrowser(BROWSER);
//	WebDriver driver=new ChromeDriver();
//	Thread.sleep(3000);
//	driver.quit();
	//}
}

