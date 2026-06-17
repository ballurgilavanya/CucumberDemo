package stepDefinations;

import org.openqa.selenium.WebDriver;

import factory.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pageObjects.DesktopPage;
import pageObjects.HomePage;

public class Desktop {
	
	WebDriver driver;
	HomePage hp;
	DesktopPage dp;
	
	@Given("User should be present in application home page and hower over on Desktop link")
	public void User_should_be_present_in_application_home_page_and_hower_over_on_Desktop_link() throws InterruptedException {
		hp=new HomePage(BaseClass.getDriver());
		hp.howerDesktop();
		Thread.sleep(5000);
		dp.displayedOnHower();
		
	}
	
	@Then("user should be able to see the different options")
	public void user_should_be_able_to_see_the_different_options() {
		dp=new DesktopPage(BaseClass.getDriver());
		dp.displayedOnHower();
	}

}
