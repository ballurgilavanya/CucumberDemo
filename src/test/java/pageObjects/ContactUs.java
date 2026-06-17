package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ContactUs extends BasePage{
	public ContactUs(WebDriver driver){
		super(driver);
}
	
	@FindBy(xpath="//*[@id=\"content\"]/h1")
	WebElement contactUsMsg;
	
	@FindBy(xpath="//*[@id=\"input-name\"]")
	WebElement name;
	
	@FindBy(xpath="//*[@id=\"input-email\"]")
	WebElement email;
	
	//@FindBy(xpath="//*[@id=\"input-enquiry\"]") 
	//WebElement enquiry;

	@FindBy(id="input-enquiry")
	WebElement enquiry;
	
	@FindBy(xpath="//*[@id=\"content\"]/form/div/div/input")
	WebElement submitBtn;
	
	public String getContactUsMsg()
	{
		return contactUsMsg.getText();
	}
	
	public void setname(String nme)
	{
		name.sendKeys(nme);
	}
	public void setEmail(String mail)
	{
		email.sendKeys(mail);
	}
	
	public void writeEnquiry(String enq)
	{
		enquiry.sendKeys(enq);
	}
	
	public void clickSubmit()
	{
		submitBtn.click();
	}
}
