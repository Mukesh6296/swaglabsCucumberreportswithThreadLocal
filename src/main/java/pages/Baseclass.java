package pages;

import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Baseclass  {
	
	private static ThreadLocal<ChromeDriver> driver = new ThreadLocal<>();
    private static ThreadLocal<WebDriverWait> wait = new ThreadLocal<>();

   public static ChromeDriver getDriver() {
	return driver.get();
}

   public static void setDriver(ChromeDriver tldriver) {
	driver.set(tldriver);
   }

   public static WebDriverWait getWait() {
	return wait.get();
   }

   public static void setWait(WebDriverWait tlwait) {
    wait.set(tlwait);
   }

   public void closeBrowser() {
		try {
			getDriver().quit();
		} catch (WebDriverException e) {
			System.out.println("close browser"+e.getMessage());
		} catch 
		(Exception e) {
			System.out.println("exception is "+e.getMessage());
		}
	}

   
   }

