package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OverviewPage extends Baseclass {
	/*
	
	public OverviewPage(ChromeDriver driver)  {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	*/
	
	public OverviewPage verifyOverviewPage() {
		
		String overviewTitle = getDriver().findElement(By.xpath("//span[@class='title']")).getText();
		if(overviewTitle.equalsIgnoreCase("CHECKOUT: OVERVIEW")) {
			System.out.println("Navigated to Overview Page");
		} else {
			System.out.println("Not navigated to Overview Page");
		}
		return this ;
	}
	
	public OverviewPage verifyPaymentInformation() {
		String paymentInfo = getDriver().findElement(By.xpath("(//div[@class='summary_value_label'])[1]")).getText();
		System.out.println("Payment Information: " + paymentInfo);
		return this;
	}
	
	public OverviewPage verifyShippingInformation() {
		String shippingInfo = getDriver().findElement(By.xpath("(//div[@class='summary_value_label'])[2]")).getText();
		System.out.println("Shipping Information: " + shippingInfo);
		return this;
	}
	public OverviewPage verifyPriceTotal() {
		String priceTotal = getDriver().findElement(By.className("summary_total_label")).getText();
		System.out.println("Price Total: " + priceTotal);
		double totalAmount = Double.parseDouble(priceTotal.replace("Total: $", ""));
		if (totalAmount > 0) {
			System.out.println("Price Total is valid: " + totalAmount);
		} else {
			throw new RuntimeException("Price Total is invalid");
			//System.out.println("Price Total is invalid: " + totalAmount);
		}
		return this;
	}


	public CompleteCheckout clickonFinish() {
		
		getDriver().findElement(By.id("finish")).click();
		
		return new CompleteCheckout();
		
	}
	
}
