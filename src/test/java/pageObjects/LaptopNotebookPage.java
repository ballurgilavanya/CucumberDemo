package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class LaptopNotebookPage extends BasePage{
	public LaptopNotebookPage(WebDriver driver) {
	super(driver);
	
	}
	
	@FindBy(xpath="//a[normalize-space()='Macs (0)']")
	WebElement lnkmacs;
	
	@FindBy(xpath="//a[normalize-space()='Windows (0)']")
	WebElement lnkWindows;
	
	@FindBy(xpath="//a[normalize-space()='Show AllLaptops & Notebooks']")
	WebElement lnkShowAll;
	
	public void allOptionsDisplayed() {
		if(lnkmacs.isDisplayed() && lnkWindows.isDisplayed() && lnkShowAll.isDisplayed()) {
			
			System.out.println("All options are displayed");
		}
	}
	
	public void clickmacs()
	{
		lnkmacs.click();
	}
	
	public void clickWindows()
	{
		lnkWindows.click();
	}
	public void clickShowAll()
	{
		lnkShowAll.click();
	}
	
	public void howeronmacs()
	{
		Actions action=new Actions(driver);
		action.moveToElement(lnkmacs).perform();
	}
	
	public void howerOnWindows()
	{
		Actions action= new Actions(driver);
		action.moveToElement(lnkWindows).perform();
	}
	
	public void howeronShowAll()
	{
		Actions action=new Actions(driver);
		action.moveToElement(lnkShowAll).perform();
	}
}

