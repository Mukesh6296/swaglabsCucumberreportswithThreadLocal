package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.github.javafaker.Faker;

public class Checkoutpage extends Baseclass {
	/*
	 public Checkoutpage(ChromeDriver driver)  {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	*/
	
	
	Faker faker = new Faker();
	
	
	public Checkoutpage verifyCheckoutPage() {
		String url = getDriver().getCurrentUrl();
		
		if(url.contains("checkout-step-one.html")) {
			System.out.println("User is in Checkout Page");
		}
		else {
			
		throw new RuntimeException("User is not in Checkout Page");
		}
		
		return this;
	}
		
		public Checkoutpage enterFirstName() {
			String firstName = faker.name().firstName();
			getDriver().findElement(By.id("first-name")).sendKeys(firstName);
			return this;
		}
		
		public Checkoutpage enterLastName() {
			String lastName = faker.name().lastName();
			getDriver().findElement(By.id("last-name")).sendKeys(lastName);
			return this;
		}
		
		public Checkoutpage enterPostalCode() {
			String postalCode = faker.address().zipCode();
			getDriver().findElement(By.id("postal-code")).sendKeys(postalCode);
			return this;
		}
		
		public OverviewPage clickonContinue() {
			getDriver().findElement(By.id("continue")).click();
			return new OverviewPage();
		}
		
		public CartPage clickonCancel() {
			getDriver().findElement(By.id("cancel")).click();
			return new CartPage();
		}
		
		
	}


