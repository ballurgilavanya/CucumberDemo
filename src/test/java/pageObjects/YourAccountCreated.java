package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class YourAccountCreated extends BasePage{
public YourAccountCreated(WebDriver driver) {
	super(driver);
}
	
	@FindBy(xpath="//*[@id=\"content\"]/h1")
	WebElement msgCreated;
	
	@FindBy(xpath="//*[@id=\"content\"]/p[4]/a")
	WebElement contactUsLink;
	
	public String getAccountCreatedMsg()
	{
		return msgCreated.getText();
	}
	
	public void clickContactUs()
	{
		contactUsLink.click();	}
}


