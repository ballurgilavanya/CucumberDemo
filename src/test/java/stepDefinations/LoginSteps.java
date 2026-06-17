/*package stepDefinations;

import io.cucumber.java.en.*;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import utilities.ExcelUtils;

import java.io.IOException;
import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import factory.BaseClass;

public class LoginSteps {

	WebDriver driver;
	LoginPage lp;
	HomePage hp;
	MyAccountPage macc;
	
	
	@Given("the user is on the nopCommerce login page")
	public void navigateToLoginPage() {
	  
		 hp=new HomePage(BaseClass.getDriver());
		 hp.clickMyAccount();
		 hp.clickLogin();
	}
	
	@When("the user enters valid credentials \\(username: {string}, password: {string})")
	public void the_user_enters_valid_credentials_username_password(String email, String pwd) throws IOException {
		
		String filepath=System.getProperty("user.dir")+"\\testdata\\Opencart_LoginData.xlsx";
		int rows=ExcelUtils.getRowCount(filepath, "Sheet1");
		for(int i=0; i<rows; i++)
		{
			String email=ExcelUtils.getCellData(filepath, Sheet1, rows, i)
		}
	
		lp=new LoginPage(BaseClass.getDriver());
		lp.setEmail(email);
		lp.setPassword(pwd);
		
		}


	@When("the user clicks on the Login button")
	public void the_user_clicks_on_the_login_button() {
	   
		lp.clickLogin();
	}

	@Then("the user should be redirected to the My Account page")
	public void the_user_should_be_redirected_to_the_my_account_page() {
		macc=new MyAccountPage(BaseClass.getDriver());
	    boolean targetpage= macc.isMyAccountPageExists();
	    Assert.assertEquals(targetpage, true);
	}

	//@Then("the user should see a welcome message")
	//public void the_user_should_see_a_welcome_message() {
	 // boolean welcometext=driver.findElement(By.xpath("//h2[normalize-space()='Welcome to our store']")).isDisplayed();
	//  Assert.assertEquals(welcometext,true);
	//  driver.quit();
	//}

}*/






