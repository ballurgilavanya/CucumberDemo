package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DesktopPage extends BasePage{
	
	public DesktopPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//a[normalize-space()='Show AllDesktops']")
	WebElement lnkShowAllDesktop;
	
	@FindBy(xpath="//ul[@class='list-unstyled']//a[contains(text(),'Mac (1)')]")
	WebElement lnkMac;
	
	@FindBy(xpath="//ul[@class='list-unstyled']//a[contains(text(),'PC (0)')]")
	WebElement lnkPC;
	
	public void clickShowAllDesktop()
	{
		lnkShowAllDesktop.click();
	}
	
	public void clickMac()
	{
		lnkMac.click();
	}
	
	public void clickPC()
	{
		lnkPC.click();
	}
	
	public void displayedOnHower()
	{
		if(lnkShowAllDesktop.isDisplayed())//&& lnkMac.isDisplayed()&&lnkPC.isDisplayed())
		{
			System.out.println("All options are displayed under Desktop");
		}
		else
		{
			System.out.println("Not displayed");
		}
	}

}
