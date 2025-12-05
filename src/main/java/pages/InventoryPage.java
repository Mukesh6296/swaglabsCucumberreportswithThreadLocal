package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class InventoryPage extends Baseclass {

	WebElement sortDropdown;
	Select select;
	String ParentWindow ="";
	/*
	public InventoryPage(ChromeDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}*/

	public InventoryPage verifyInventoryPage() {
		getWait().until(ExpectedConditions.urlContains("inventory.html"));
		String url = getDriver().getCurrentUrl();
		if (url.contains("inventory.html")) {
			System.out.println("Landed on Inventory Page");
		} else {
			System.out.println("Not on Inventory Page");
	}
		
		return this;
}
	
	public InventoryPage sortByLowToHigh() {
		getWait().until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//select[@class='product_sort_container']")));
	sortDropdown = getDriver().findElement(By.className("product_sort_container"));
        select = new Select(sortDropdown);
        select.selectByVisibleText("Price (low to high)");
        return this;
}
	
	public InventoryPage sortByHightoLow() {
		getWait().until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//select[@class='product_sort_container']")));
	sortDropdown = getDriver().findElement(By.className("product_sort_container"));
        select = new Select(sortDropdown);
        select.selectByVisibleText("Price (high to low)");
        return this;
}
	
	public InventoryPage addFirstItemToCart() {
		getWait().until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//button[contains(text(),'Add to cart')])[1]")));
		getDriver().findElement(By.xpath("(//button[contains(text(),'Add to cart')])[1]")).click();
		return this;
	}
	
	public InventoryPage addLeastPricedItemToCart() 
	{
	    List<WebElement> priceElements = getDriver().findElements(By.className("inventory_item_price"));
        List<Double> prices = new ArrayList<>();

        for (WebElement priceEl : priceElements) {
            String priceText = priceEl.getText().replace("$", "");
            prices.add(Double.parseDouble(priceText));
        }
        Collections.sort(prices);
     System.out.println(prices);
		Double leastPrice = prices.get(0);
		String leastPriceStr = "$" + String.format("%.2f", leastPrice);

		for (WebElement priceEl : priceElements) {
			if (priceEl.getText().equals(leastPriceStr)) {
			WebElement parent = priceEl.findElement(By.xpath("//div[@class='inventory_item_price']"));
				WebElement addToCartButton = parent.findElement(By.xpath("//div[@class='inventory_item_price']/following-sibling::button"));
				addToCartButton.click();
				break;
			}
		}
		return this;
	}
	public InventoryPage addHighestPricedItemToCart() 
	{
	    List<WebElement> priceElements = getDriver().findElements(By.className("inventory_item_price"));
		List<Double> prices = new ArrayList<>();

		for (WebElement priceEl : priceElements) {
			String priceText = priceEl.getText().replace("$", "");
			prices.add(Double.parseDouble(priceText));
		}
		Collections.sort(prices);
	 System.out.println(prices);
		Double highestPrice = prices.get(prices.size() - 1);
		String highestPriceStr = "$" + String.format("%.2f", highestPrice);

		for (WebElement priceEl : priceElements) {
			if (priceEl.getText().equals(highestPriceStr)) {
			WebElement parent = priceEl.findElement(By.xpath("//div[@class='inventory_item_price']"));
				WebElement addToCartButton = parent.findElement(By.xpath("//div[@class='inventory_item_price']/following-sibling::button"));
				addToCartButton.click();
				break;
			}
		}
		return this;
	}
	
	public InventoryPage addFirstThreeItems() 
	{
		getWait().until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//button[contains(text(),'Add to cart')])[1]")));
	List<WebElement> Items =	getDriver().findElements(By.xpath("//button[contains(text(),'Add to cart')]"));
      
	for( WebElement item:Items) 
	{
		if(Items.indexOf(item)<3) {
			item.click();
		}
		
	}
	return this;
	
	}
	
	public InventoryPage verifyCartItems(int itemCount) 
	{
		getWait().until(ExpectedConditions.visibilityOfElementLocated(By.className("shopping_cart_badge")));
		String itemCountStr = String.valueOf(itemCount);
		String cartCount = getDriver().findElement(By.className("shopping_cart_badge")).getText();
		if (cartCount.equals(itemCountStr)) {
			System.out.println("Cart shows " + itemCount + " items added.");
		} else {
			System.out.println("Cart item count mismatch. Expected: " + itemCount + ", Found: " + cartCount);
		}
		return this;
	}
	 public CartPage clickOnCartButton() {
	        try {
	            getWait().until(ExpectedConditions.visibilityOfElementLocated(By.className("shopping_cart_link")));
	            getDriver().findElement(By.className("shopping_cart_link")).click();
	        } catch (Exception e)
	        {
	            System.out.println(e.getMessage());
	    }
	        
	        return new CartPage();
}
	 
	 public InventoryPage scrollToFooter() {
		 getWait().until(ExpectedConditions.visibilityOfElementLocated(By.tagName("footer")));
		 WebElement footer = getDriver().findElement(By.tagName("footer"));
		 getDriver().executeScript("arguments[0].scrollIntoView(true);", footer);
		 return this;
	 }
	 
	 public InventoryPage verifySocialMediaLinks() {
		 
	ParentWindow=	 getDriver().getWindowHandle();
		 getWait().until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[contains(@class,'social')]")));
		 
		 List<WebElement> socialLinks = getDriver().findElements(By.xpath("//ul[contains(@class,'social')]/li/a"));
		 for (WebElement link : socialLinks) {
			 if (link.isDisplayed()) {
				 
				 System.out.println("Social media link is present: " + link.getText());
				 getWait().until(ExpectedConditions.elementToBeClickable(link));				 
				 link.click();
				 
			 } else {
				 System.out.println("Social media link is missing.");
			 }
		 }
		 return this;
		 
	 }

	 public void closeSocialMediaLinks() {
		System.out.println(ParentWindow);
		 List<String> windowHandles = new ArrayList<>(getDriver().getWindowHandles());
		 for (String handle : windowHandles) {
			 if (!handle.equals(ParentWindow)) {
				 getDriver().switchTo().window(handle);
				 System.out.println("Closing window: " +getDriver().getTitle());
				 getDriver().close();
			 }
		 }
			 getDriver().switchTo().window(ParentWindow);
			
	 }
	 
	 
}
