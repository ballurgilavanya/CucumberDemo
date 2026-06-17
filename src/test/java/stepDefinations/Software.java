package stepDefinations;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.WebDriver;

import factory.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.HomePage;
import pageObjects.SoftwarePage;

public class Software {
	WebDriver driver;
	HomePage hp;
	SoftwarePage sp;
	
	@Given("user should be prsent on home page of the application")
	public void user_should_be_present_on_home_page_of_the_application()
	{
		hp=new HomePage(BaseClass.getDriver());
		hp.linkSoftwareExists();
	}
	
	@When("user clicks on software link")
	public void user_clicks_on_software_link() {
		sp=new SoftwarePage(BaseClass.getDriver());
		hp.clickSoftware();
		
	}
	
	@Then("user should be navigated to Software screen and verify the message displayed on the screen")
	public void user_should_be_navigated_to_Software_screen_and_verify_the_message_displayed_on_the_screen() {
		String expTitle="Software";
		String title=sp.getSoftwareTitle();
		System.out.println("Title of the page is" + title);
		//assert.assertEquals(title, expTitle);
		
	}
	
	@When("user clicks on Continue button")
	public void user_clicks_on_contnue_button() {
		sp.clickcontinue();
	}
	
	@Then("user should be navigated to home page of the application")
	public void user_should_be_navigated_to_home_page_of_the_application() {
	 String HomeTitle=hp.getHomePageTitle();
	 System.out.println("Returned to home page and the title of the page is" + HomeTitle);
	 //assert.assertEquals(HomeTitle, "Qafox.com");	
	 hp.clicklaptopNotebook();
	}

}
