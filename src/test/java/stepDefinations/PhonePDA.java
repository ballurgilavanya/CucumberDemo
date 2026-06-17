package stepDefinations;

import org.openqa.selenium.WebDriver;

import factory.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.HomePage;
import pageObjects.PhonePDAPage;
import pageObjects.ProductComparisonPage;

public class PhonePDA {
	
	WebDriver driver;
	HomePage hp;
	PhonePDAPage pdp;
	ProductComparisonPage pcp;

	
	@Given("User is on NopCommerce Page")
	public void user_is_on_nop_commerce_page() {
	    hp=new HomePage(BaseClass.getDriver());
	    hp.linkPhonePDAExists();
	   // hp.clickPhonePDA();
	    
	}

	@When("user clicks on PhonePDA link")
	public void user_clicks_on_phone_pda_link() {
		pdp=new PhonePDAPage(BaseClass.getDriver());
		hp.clickPhonePDA();
		
	   
	}

	@Then("user should be redirected to PhonePDA page sccessfully")
	public void user_should_be_redirected_to_phone_pda_page_sccessfully() {
		pdp=new PhonePDAPage(BaseClass.getDriver());
	   // pdp.isheadingDisplayed();
	    boolean disp= pdp.isheadingDisplayed();
	}

	@Then("user should see the title of the page")
	public void user_should_see_the_title_of_the_page() {
		pdp=new PhonePDAPage(BaseClass.getDriver());
		boolean disp= pdp.isheadingDisplayed();
		if(disp==true)
		{
			System.out.println("Title is displayed");
			
		}
		else
		{
			System.out.println("Title is not displayed");
		}
	}

	@When("user clicks on Add To cart button")
	public void user_clicks_on_add_to_cart_button() throws InterruptedException {
		pdp=new PhonePDAPage(BaseClass.getDriver());
	    pdp.clickAddToCart();
	    Thread.sleep(2000);
	}
/*	@Then("user should see the product added into the cart successfully")
	public void user_should_see_the_product_added_into_the_cart_successfully() {
		pdp=new PhonePDAPage(BaseClass.getDriver());
	   
	} */

	@When("user clicks on Add to Wishlist butto")
	public void user_clicks_on_add_to_wishlist_butto() {
		pdp=new PhonePDAPage(BaseClass.getDriver());
	    pdp.clickAddToWishList();
	}

/*	@Then("user should see product added into wishlist")
	public void user_should_see_product_added_into_wishlist() {
		pdp=new PhonePDAPage(BaseClass.getDriver());
	    
	}*/
	
	@When("compare the products")
	public void compare_the_products() throws InterruptedException
	{
		pdp=new PhonePDAPage(BaseClass.getDriver());
		pdp.clickcompare1();
		Thread.sleep(2000);
		pdp.clickcompare2();
		Thread.sleep(2000);
		pdp.clickcompare();
				
	}
	@Then("user should be navigated to Product Comparison page Successfully")
	public void user_should_be_navigated_to_product_comparison_page_sucessfully()
	{
		pcp=new ProductComparisonPage(BaseClass.getDriver());
		boolean disp=pcp.isheadingDisplayed();
		if(disp==true)
		{
			System.out.println("User is navigated to Product Comparison Scren successfully");
			
		}
		else
		{
			System.out.println("User is not navigated to product comparison screen");
		}

		String heading=pcp.getHeading();
		System.out.println(heading);
	}
	@When ("remove the products from comparison list")
	public void remove_the_product_from_comparison_list() throws InterruptedException
	{
		pcp=new ProductComparisonPage(BaseClass.getDriver());
				pcp.clickremoveproduct2();
				Thread.sleep(2000);
		        pcp.clickremoveproduct1();
		        Thread.sleep(2000);
		      String s=  pcp.gettxtnoproduct();
		      System.out.println(s);
	}
}
