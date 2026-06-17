/*package stepDefinations;

import org.openqa.selenium.WebDriver;

import org.testng.Assert;

import factory.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.AccountRegistrationPage;
import pageObjects.ContactUs;
import pageObjects.HomePage;
import pageObjects.YourAccountCreated;

public class RegistrationSteps {
	WebDriver driver;
	HomePage hp;
	AccountRegistrationPage arp;
	YourAccountCreated yac;
	ContactUs cu;
	BaseClass bc;

	@Given("the user navigates to Register Account page")
	public void the_user_navigates_to_register_account_page() {
		hp=new HomePage(BaseClass.getDriver());
	    hp.clickMyAccount();
	    hp.clickRegister();
	  //  throw new io.cucumber.java.PendingException();
	}

	 @When("the user enters the {string}, {string},{string},{string},{string} and {string}")
	    public void the_user_enters_the_and(String firstName, String lastName, String telephone,
	                                         String password, String email, String confirmPassword) {
		    bc=new BaseClass();
		    String random= bc.randomeString();
	        arp = new AccountRegistrationPage(BaseClass.getDriver());
	        
	        arp.setfirstName(firstName);
	        arp.setlastName(lastName);
	        arp.setTelephone(telephone);
	        arp.setPassword(password);
	        arp.setEmail(random+email);
	        arp.setConfirmPassword(confirmPassword);
	    }

	@When("the user selects Privacy Policy")
	public void the_user_selects_privacy_policy() {
	 arp.clickSubscribe();
	 arp.clickPrivacyPolicy();
	 
	  //  throw new io.cucumber.java.PendingException();
	}

	@When("the user clicks on Continue button")
	public void the_user_clicks_on_continue_button() {
	    arp.clickContinue();
	  //  throw new io.cucumber.java.PendingException();
	}

	@Then("the user should see a message Your Account has been Created")
	public void the_user_should_see_a_message_your_account_has_been_created()
	{
		yac=new YourAccountCreated(BaseClass.getDriver());
		String title= yac.getAccountCreatedMsg();
		String expectedMessage="Your Account Has Been Created!";
		System.out.println(title);
		Assert.assertEquals(title, expectedMessage);
	}


@Given("the user should see a message Your Account has been created screen")
public void the_user_should_see_a_message_your_account_has_been_created_screen() {
	yac=new YourAccountCreated(BaseClass.getDriver());
	String title= yac.getAccountCreatedMsg();
	String expectedMessage="Your Account Has Been Created!";
	System.out.println(title);
	Assert.assertEquals(title, expectedMessage);
    
}

@When("user clicks on Contact Us link")
public void user_clicks_on_contact_us_link() {
	cu=new ContactUs(BaseClass.getDriver());
    yac.clickContactUs();
    String msg= cu.getContactUsMsg();
    
}


@When("user enters the {string},{string},{string}")
public void user_enters_the(String name, String email, String enquiry) {
	
	String random= bc.randomeString();
	cu.setname(name);
	cu.setEmail(random+email);
	cu.writeEnquiry("Test");
	cu.clickSubmit();
    
}

}*/

