package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage {
	public AccountRegistrationPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//*[@id=\"input-firstname\"]")
	WebElement txtFirstName;
	
	@FindBy(xpath="//*[@id=\"input-lastname\"]")
	WebElement txtLastName;
	
	@FindBy(xpath="//*[@id=\"input-email\"]")
	WebElement txtEmail;
	
	@FindBy(xpath="//*[@id=\"input-telephone\"]")
	WebElement txtTelephone;
	
	@FindBy(xpath="//*[@id=\"input-password\"]")
	WebElement txtpassword;

	@FindBy(xpath="//*[@id=\"input-confirm\"]")
	WebElement txtconfirmPassword;
	
	@FindBy(xpath="//*[@id=\"content\"]/form/fieldset[3]/div/div/label[2]/input")
	WebElement clkSubscribe;
	
	@FindBy(xpath="//*[@id=\"content\"]/form/div/div/input[1]")
	WebElement clkPrivacyPolicy;
	
	@FindBy(xpath="//*[@id=\"content\"]/form/div/div/input[2]")
	WebElement clkContinue;
	
	public void setfirstName(String firstName)
	{
		txtFirstName.sendKeys(firstName);
	}
	
	public void setlastName(String lastName)
	{
         txtLastName.sendKeys(lastName);
	}
	
	public void setEmail(String email)
	{
		txtEmail.sendKeys(email);
	}
	
	public void setTelephone(String telephone)
	{
		txtTelephone.sendKeys(telephone);
	}
	public void setPassword(String password)
	{
		txtpassword.sendKeys(password);
	}
	public void setConfirmPassword(String confirmPassword)
	{
		txtconfirmPassword.sendKeys(confirmPassword);
		
	}
	public void clickSubscribe()
	{
		clkSubscribe.click();
	}
	
	public void clickPrivacyPolicy()
	{
		clkPrivacyPolicy.click();
	}
	public void clickContinue()
	{
		clkContinue.click();
	}
}
