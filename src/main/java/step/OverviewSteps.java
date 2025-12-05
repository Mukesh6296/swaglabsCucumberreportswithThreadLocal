package step;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.Baseclass;
import pages.OverviewPage;

public class OverviewSteps extends Baseclass {
	OverviewPage ovw = new OverviewPage();

	@Then("Verify that payment Information is genrated automatically")
	public void verify_that_payment_information_is_genrated_automatically() 
	{
		
	     ovw.verifyOverviewPage();
	}
	@Then("Check  Shipping information is available")
	public void check_shipping_information_is_available() {
	    ovw.verifyShippingInformation();
	}
	@Then("verify Price total is available")
	public void verify_price_total_is_available() {
	    ovw.verifyPriceTotal();
	}
	@And("click Finish")
	public void click_finish() {
	 ovw.clickonFinish();
	}
}
