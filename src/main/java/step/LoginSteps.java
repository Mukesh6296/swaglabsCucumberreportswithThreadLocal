package step;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.And;
import io.cucumber.java.en.But;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.Baseclass;
import pages.InventoryPage;
import pages.LoginPage;


public class LoginSteps extends Baseclass {
	LoginPage lp ;
	InventoryPage ip ;
	
	@Given("Launch the browser")
	public void launch_the_browser() {
		ChromeOptions co = new ChromeOptions();
        co.addArguments("--guest");
        setDriver(new ChromeDriver(co));
        
        setWait(new WebDriverWait(getDriver(), Duration.ofSeconds(10)));
	  //  getDriver() = new ChromeDriver(co);
		getDriver().manage().window().maximize();
		 lp = new LoginPage();
	        ip = new InventoryPage();
	}
	@And("Load the url")
	public void load_the_url() {
		getDriver().get("https://www.saucedemo.com/");
	}
	@And("Enter the username as {string}")
	    public void enterusername(String Username)
	{
		lp.enterUsername(Username);
		}
	
	@And("Enter the password as {string}")
		public void enterpassword(String Password) {
			lp.enterPassword(Password);
	}
	@When("Click on Login button")
	public void click_on_login_button() {
		lp.clickLogin();
	}
	@Then("It should be logged in")
	
	public void it_should_be_logged_in() {
		    ip.verifyInventoryPage();
	}
	
	@But("It should error message")
	public void it_should_error() {
	   
	    lp.it_should_error_message();
	}
	@And("close the browser")
	public void close_the_browser() {
	   closeBrowser();
	    
	}

}
