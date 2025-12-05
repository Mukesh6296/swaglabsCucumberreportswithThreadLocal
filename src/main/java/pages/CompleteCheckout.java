package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;



public class CompleteCheckout extends Baseclass {
	/*
	public CompleteCheckout(ChromeDriver driver)  {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	*/
	public CompleteCheckout verifyCompleteCheckoutPage() {
		String url = getDriver().getCurrentUrl();
		
		if(url.contains("checkout-complete.html")) {
			System.out.println("User is in Complete Checkout Page");
		}
		else {
			
		throw new RuntimeException("User is not in Complete Checkout Page");
		}
		
		return this;
	}
	
	public CompleteCheckout verifyOrderCompletion()
	{
		String completionMessage = getDriver().findElement(By.className("complete-header")).getText();
		if(completionMessage.equalsIgnoreCase("Thank you for your order!")) {
			System.out.println("Order completed successfully: " + completionMessage);
		} else {
			throw new RuntimeException("Order completion failed");
		}
		return this;
	}
	

	
	public InventoryPage clickBackHome() {
		getDriver().findElement(By.id("back-to-products")).click();
		return new InventoryPage();
	}
	
	public void dispatchOrderConfirmationMessage()
	{
		String expected = "Your order has been dispatched, and will arrive just as fast as the pony can get there!";
String actual=	getDriver().findElement(By.xpath("//div[text()='Your order has been dispatched, and will arrive just as fast as the pony can get there!']")).getText();
	Assert.assertEquals(actual, expected);
	
	}
	
	
}
