package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage extends Baseclass{

	/*
	public CartPage(ChromeDriver driver)  {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}*/
	
	public  CartPage verifyCartPage() 
	{
		getWait().until(ExpectedConditions.urlContains("cart.html"));
		String url = getDriver().getCurrentUrl();
		if (url.contains("cart.html")) {
			System.out.println("Landed on Cart Page");
		} else {
			System.out.println("Not on Cart Page");
		}
		return this;
	}
	
	public CartPage removeAddedItemsFromCart() throws InterruptedException {
		
		
		
	
		List<WebElement> cartval = getDriver().findElements(By.xpath("//button[text()='Remove']"));
		
		int cartvalsize =	cartval.size();
		System.out.println("before removal"+cartvalsize);
		
		for(WebElement remove : cartval)
		{
		
			Thread.sleep(Duration.ofSeconds(5));
				remove.click();
		
		
		}
	
	return this;
}
	
	public InventoryPage continueShopping() {

		getWait().until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(),'Continue Shopping')]")));
		JavascriptExecutor js = (JavascriptExecutor) getDriver();
	WebElement continueshopping =	getDriver().findElement(By.xpath("//button[contains(text(),'Continue Shopping')]"));
	js.executeScript("arguments[0].scrollIntoView(true);", continueshopping);
		
		continueshopping.click();
		getWait().until(ExpectedConditions.urlContains("inventory.html"));
		String url = getDriver().getCurrentUrl();
		if (url.contains("inventory.html")) {
			System.out.println("Landed on Inventory Page");
		} else {
			System.out.println("Not on Inventory Page");
	}
		return new InventoryPage();
		

	}	
	
	public CartPage verifyCartShowsThreeItems() {
		// TODO Auto-generated method stub //span[contains(@data-test,"shopping-cart-badge")]
		
		getWait().until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(@data-test,'shopping-cart-badge')]")));
		String cartItems = getDriver().findElement(By.xpath("//span[contains(@data-test,'shopping-cart-badge')]")).getText();
		if(cartItems.equals("3")) {
			System.out.println("Cart shows 3 items as expected");
			} else {
				
				System.out.println("Cart does not show 3 items, actual items: " + cartItems);
		
			}
		return this;
		
	}
	
	public Checkoutpage clickoncheckout()
	{
	
		getWait().until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(),'Checkout')]")));
		
		getDriver().findElement(By.xpath("//button[contains(text(),'Checkout')]")).click();
		
		
		return new Checkoutpage();
	}
}
