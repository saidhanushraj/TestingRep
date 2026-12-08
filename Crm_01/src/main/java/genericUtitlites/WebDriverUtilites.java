package genericUtitlites;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtilites {
	
	//launch the browser
	 UtilityClassObject utilCobj=new UtilityClassObject();

    public WebDriver launchTheBrowser(String browser) {
    	WebDriver driver = null;

        if (browser.equalsIgnoreCase("chrome")) {
        	
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } else {
            driver = new ChromeDriver();
        }
        
        utilCobj.setDriver(driver);
        return utilCobj.getDriver();
        //return driver;
    }
	 
	
		// maximize the window
		public void maximizeTheWindow() {
			utilCobj.getDriver().manage().window().maximize();
		}
		
		// Navigate to an appln
		public void navigateToAppln(String url) {
			utilCobj.getDriver().get(url);
		}
		
		// fetch the title
		public String fetchTheTitle() {
			String title = utilCobj.getDriver().getTitle();
			return title;
		}
		
		//fetch the current url
		public String getCurrentUrl()
		{
			String url=utilCobj.getDriver().getCurrentUrl();
			return url;
		}
		
		//fetch the pagesource
		public String getPageSource()
		{
			String page=utilCobj.getDriver().getPageSource();
			return page;
		}
		
		// maximize the window
		public void minimizeTheWindow() {
			utilCobj.getDriver().manage().window().minimize();;
		}
		
		// maximize the window
		public void fullscreenTheWindow() {
			utilCobj.getDriver().manage().window().fullscreen();
		}
		
		//fetch the window size by using getsize 
		public Dimension getSizeOfTheWindow()
		{
			return utilCobj.getDriver().manage().window().getSize();
		}
		
		//fecth the postions of wndow by using getPosition
		public Point getpositionOfTheWindow()
		{
			return utilCobj.getDriver().manage().window().getPosition();
		}
		
		//navigate to back page
		public void navigate_back()
		{
			utilCobj.getDriver().navigate().back();
		}
		
		//navigate to forward page
		public void navigate_forward() {
			utilCobj.getDriver().navigate().forward();
		}
		
		
		//navigate to web page and refersh
		public void navigate_refresh()
		{
			utilCobj.getDriver().navigate().refresh();
		}

		//navigate to url using to("url") method
		public void navigate_to(String url)
		{
			utilCobj.getDriver().navigate().to(url);
		}
		
		//navigate to new url web page
		public void navigate_ToStringUrl(String url) throws MalformedURLException
		{
			utilCobj.getDriver().navigate().to(new URL(url));
		}
		
		//fetch single window
		public String fetchWindowID()
		{
			String wid=utilCobj.getDriver().getWindowHandle();
			return wid;
		}
				
		//fetch the multiple windows by Url of the WebPage
		public void fetchMultipleWindowByUrl(String paritialWindow)
		{
			Set<String> windows=utilCobj.getDriver().getWindowHandles();
			for (String winds : windows) {
				utilCobj.getDriver().switchTo().window(winds);
				if(utilCobj.getDriver().getCurrentUrl().contains(paritialWindow)) {
					utilCobj.getDriver().switchTo().window(paritialWindow);
					break;
				}
			}
			
		}
		
		//fetch the multiple windows by Title of the WebPage
		public void fetchMultipleWindowByTitle(String paritialWindow)
		{
			Set<String> windows=utilCobj.getDriver().getWindowHandles();
			for (String winds : windows) {
				utilCobj.getDriver().switchTo().window(winds);
				if(utilCobj.getDriver().getTitle().contains(paritialWindow)) {
					utilCobj.getDriver().switchTo().window(paritialWindow);
					break;
				}
			}
					
		}
				
		//switchto navigate to multple windows
		public void switchToWindows(String wid)
		{
			utilCobj.getDriver().switchTo().window(wid);
		}
		
		//set the window size
		public void setWindowSize(int width,int height)
		{
			utilCobj.getDriver().manage().window().setSize(new Dimension(width, height));;
			
		}
		
		public void setPosition(int x,int y)
		{
			utilCobj.getDriver().manage().window().setPosition(new Point(x, y));
		}
		
		//Implicit wait
		public void implicitWait() {
			utilCobj.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		}
		
		//Explicit Wait for Element ToBeClickable
		
		WebDriverWait wait=new WebDriverWait(utilCobj.getDriver(),Duration.ofSeconds(15));
		public void elementToClickableExplicitWait(WebElement element) {
			
			wait.until(ExpectedConditions.elementToBeClickable(element));
		}
		
		//Explicit Wait for visibilityOfElementLocated
		public void visibilityOfElementLocatedExWait(String path) {
			wait.until(ExpectedConditions.visibilityOfElementLocated((By.className(path))));
		}
		
		//close the window
		public void closeWindow()
		{
			utilCobj.getDriver().close();
		}
		
		//quit the window
		public void quitWindow()
		{
			utilCobj.getDriver().quit();
		}


}
