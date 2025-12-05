package step;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.Baseclass;
import pages.Checkoutpage;

public class CheckoutSteps extends Baseclass 
{
	
	Checkoutpage checkoutpage = new Checkoutpage();

	@And ("Verify that user is in checkoutPage")
	public void verify_that_user_is_in_checkout_page() {
	 
		checkoutpage.verifyCheckoutPage();
	}
	@Then("Enter Firstname")
	public void enter_firstname() {
	    checkoutpage.enterFirstName();
	}
	@Then("Enter SecondName")
	public void enter_second_name() {
			    checkoutpage.enterLastName();
	}
	@Then("Enter Postal Code")
	public void enter_postal_code() {
			    checkoutpage.enterPostalCode();
	}
	@Then("Click cancel button takes back to cart page")
	public void click_cancel_button_takes_back_to_cart_page() {
	    checkoutpage.clickonCancel();
	}
	@Then("Click continue button takes back to checkout overview page")
	public void click_continue_button_takes_back_to_checkout_overview_page() {
	   checkoutpage.clickonContinue();
	}
}
