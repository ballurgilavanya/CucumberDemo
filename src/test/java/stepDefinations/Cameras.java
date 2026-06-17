package stepDefinations;

import org.openqa.selenium.WebDriver;

import factory.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.HomePage;

public class Cameras {
	WebDriver driver;
	HomePage hp;
	
	@Given("User is on NopCommerce Home Page")
	public void user_is_on_nop_commerce_home_page() {
		hp=new HomePage(BaseClass.getDriver());
		
	}
		
		
	@When("user clicks on cameras link")
	public void user_clicks_on_cameras_link() {
	    
		
	}

	@Then("user should be redirected to cameras page sccessfully")
	public void user_should_be_redirected_to_cameras_page_sccessfully() {
	    
		
	}
	

}
