package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class LoginPage extends Baseclass {

	
	/*
	public LoginPage(ChromeDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}*/

	public LoginPage enterUsername(String username) {
		try {
			getWait().until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[contains(@id,'user-name')]")));
			getDriver().findElement(By.xpath("//input[contains(@id,'user-name')]")).sendKeys(username);
			return this;
		} catch (WebDriverException e) {
			handleException(e, "enter username");
			return this; // unreachable, kept for compilation
		} catch (Exception e) {
			handleException(e, "enter username");
			return this; // unreachable
		}

	}
	
	public LoginPage enterPassword(String password) {
		try {
			getWait().until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[contains(@id,'password')]")));
			getDriver().findElement(By.xpath("//input[contains(@id,'password')]")).sendKeys(password);
			return this;
		} catch (WebDriverException e) {
			handleException(e, "enter password");
			return this;
		} catch (Exception e) {
			handleException(e, "enter password");
			return this;
		}
	}
	
	public InventoryPage clickLogin() {
		try {
			getWait().until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[contains(@id,'login-button')]")));
			getDriver().findElement(By.xpath("//input[contains(@id,'login-button')]")).click();
			return new InventoryPage();
		} catch (WebDriverException e) {
			handleException(e, "click login button");
			return null; // unreachable but keeps compiler happy
		} catch (Exception e) {
			handleException(e, "click login button");
			return null;
		}
	}
	
	public LoginPage it_should_error_message() {
		try {
			getWait().until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h3[@data-test='error']")));
			String errormsg = getDriver().findElement(By.xpath("//h3[@data-test='error']")).getText();
			System.out.println("The error message displayed is: " + errormsg);
			return this;
		} catch (WebDriverException e) {
			handleException(e, "read error message");
			return this;
		} catch (Exception e) {
			handleException(e, "read error message");
			return this;
		}
	}

	
	
	// helper for consistent error handling and logging
	private void handleException(Exception e, String action) {
		String msg = "LoginPage: failed to " + action + " - " + e.getClass().getSimpleName() + ": " + e.getMessage();
		System.err.println(msg);
		e.printStackTrace();
		
		throw new RuntimeException(msg, e);
	}


}