package step;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.Baseclass;
import pages.CompleteCheckout;

public class CheckoutCompleteSteps extends Baseclass {
	
	CompleteCheckout cc = new CompleteCheckout();

	@Then("verify landed on order completion page")
	public void verify_landed_on_order_completion_page() {
	  cc.verifyCompleteCheckoutPage();
	}
	@And("verify order completed message is displayed")
	public void verify_order_completed_message_is_displayed() {
		cc.verifyOrderCompletion();
	}
	@And("verify the dispatch details are displayed")
	public void verify_the_dispatch_details_are_displayed() {
	
		cc.dispatchOrderConfirmationMessage();
	}
	@Then("click on back to home takes back to inventory page")
	public void click_on_back_to_home_takes_back_to_inventory_page() {
	    cc.clickBackHome();
	}
	
}
