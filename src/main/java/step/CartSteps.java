package step;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.Baseclass;
import pages.CartPage;

public class CartSteps extends Baseclass {

	CartPage cp = new CartPage();

@Then("Navigate to the cart page")
public void navigate_to_the_cart_page() 
{
	
	cp.verifyCartPage();
}


@And("Remove the added items from the cart")
public void remove_the_added_items_from_the_cart() throws InterruptedException {
   cp.removeAddedItemsFromCart();
}
@Then("scrolldown and go back to continue shopping")
public void scrolldown_and_go_back_to_continue_shopping() {
   cp.continueShopping();
}


@And ("click on the checkout button")
public void click_on_the_checkout_button() {
    cp.clickoncheckout();
}

}