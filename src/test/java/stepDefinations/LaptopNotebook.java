package stepDefinations;

import org.openqa.selenium.WebDriver;

import factory.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.HomePage;
import pageObjects.LaptopNotebookPage;

public class LaptopNotebook {
	WebDriver driver;
	HomePage hp;
	LaptopNotebookPage ln;
	
	@Given("user should see the header of the page")
	public void user_should_see_the_header_of_the_page()
	{
		hp=new HomePage(BaseClass.getDriver());
		ln=new LaptopNotebookPage(BaseClass.getDriver());
		String title= hp.getHomePageTitle();
		System.out.println(title);
	}
	
	@When("user clicks on Laptop notebook link")
	public void When_user_clicks_on_Laptop_notebook_link() throws InterruptedException {
		hp.clicklaptopNotebook();
		Thread.sleep(2000);
		//ln.allOptionsDisplayed();
	}
	
	@Then("user should be able to see the available options")
	public void user_should_be_able_to_see_the_available_options() {
		ln.allOptionsDisplayed();
		ln.howeronShowAll();
		ln.howerOnWindows();
		ln.howeronmacs();
		ln.clickShowAll();
	}

}
