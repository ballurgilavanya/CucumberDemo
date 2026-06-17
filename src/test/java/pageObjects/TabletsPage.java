package pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class TabletsPage extends BasePage{
	public TabletsPage(WebDriver driver)
	{
		super(driver);
}
	
	@FindBy(xpath= "//*[@id=\"input-sort\"]")
	WebElement drpSortBy;

	@FindBy(xpath= "//*[@id=\"content\"]/h2")
	WebElement txtHeading;
	
	@FindBy(id= "compare-total")
	WebElement clkProductCompare;
	
	public void selectSortBy(String sortBy)
	{
		Select drpSort=new Select(drpSortBy);
		drpSort.selectByVisibleText(sortBy);
		
	}
	
	public void getDrpoptions()
	{
		Select drpSort=new Select(drpSortBy);
		System.out.println("Options in Sortby drop down are");
		List<WebElement> options=drpSort.getOptions();
		for(WebElement option:options)
		{
			System.out.println(option.getText());
		}
		
	}
	
	public void isHeadingDisplayed()
	{
		if(txtHeading.isDisplayed()) {
			System.out.println("Heading is displayed");
			
		}
		else
		{
			System.out.println("Heading is not displayed");
		}
	}
	
	public void clickproductCompare()
	{
		boolean s= clkProductCompare.isDisplayed();
		if(s==true)
		{
			System.out.println("Product Compare link is dsiplayed");
			
		}
		else
		{
			System.out.println("Product compare link is not dsisplayed");
		}
		clkProductCompare.click();
	}
}
