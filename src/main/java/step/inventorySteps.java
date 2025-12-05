package step;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pages.Baseclass;
import pages.InventoryPage;

public class inventorySteps extends Baseclass {
	
	InventoryPage ip =new InventoryPage();
	
	@And("Click on the dropdown to sort the items low to high")
	public void click_on_the_dropdown_to_sort_the_items() {
	   ip.sortByLowToHigh();
	}
	
	@And("Click on the dropdown to sort the items high to low")
	public void click_on_the_dropdown_to_sort_the_items_high_to_low() {
	   
	}
	
	@Then("Add the First Item from the listed product")
	public void add_the_first_item_from_the_listed_product() {
	   ip.addFirstItemToCart();
	   
	}
	 
	@Then("Add the least priced  Item from the listed product")
	public void add_the_least_priced_item_from_the_listed_product() {
	  ip.addLeastPricedItemToCart();
	}
	@Then("Add the highest priced  Item from the listed product")
	public void add_the_highest_priced_item_from_the_listed_product() {
	   ip.addHighestPricedItemToCart();
	}
	@Then("Add the first three items")
	public void add_the_first_three_items()
	{
	  ip.addFirstThreeItems();
	}
	@Then("Verify in the cart shows {int} items added")
	public void verify_in_the_cart_shows_items_added(Integer int1) 
	{
	    ip.verifyCartItems(int1);
	}

	@Then("Click on Cart button")
	public void click_on_cart_button() {
   ip.clickOnCartButton();
	}
	@And("scroll down to the footer of the page")
	public void scroll_down_to_the_footer_of_the_page() {
	    ip.scrollToFooter();
	}
	@Then("verify the social media links where present")
	public void verify_the_social_media_links_where_present() {
	    ip.verifySocialMediaLinks();
	}
	@Then("close the site one by one")
	public void close_the_site_one_by_one() {
	    ip.closeSocialMediaLinks();
	}
    
}
