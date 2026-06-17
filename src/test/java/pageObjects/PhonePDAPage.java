package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PhonePDAPage extends BasePage{
	public PhonePDAPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath="//*[@id=\"content\"]/div[2]/div[2]/div/div[1]/a/img")
	WebElement imgiPhone;
	
	@FindBy(xpath="//*[@id=\"content\"]/div[2]/div[1]/div/div[2]/div[2]/button[1]")
	WebElement btnAddTocart;
	
	@FindBy(xpath="//*[@id=\"content\"]/div[2]/div[1]/div/div[2]/div[2]/button[2]")
	WebElement btnAddToWishList;
	
	@FindBy(xpath="//*[@id=\"content\"]/h2")
	WebElement txtheadingph;
	
	@FindBy(xpath="//*[@id=\"content\"]/div[2]/div[1]/div/div[2]/div[2]/button[3]")
	WebElement btncompare1;
	
	@FindBy(xpath="//*[@id=\"content\"]/div[2]/div[2]/div/div[2]/div[2]/button[3]")
	WebElement btncompare2;
	
	@FindBy(xpath="//*[@id=\"compare-total\"]")
	WebElement btncompare;
	
	public void clickiPhone()
	{
		imgiPhone.click();
	}
	
	public void clickAddToCart()
	{
		btnAddTocart.click();
	}
	
	public void clickAddToWishList()
	{
		btnAddToWishList.click();
	}
	
	public boolean isheadingDisplayed()
	{
		return txtheadingph.isDisplayed();
					
	}
	
	public void clickcompare1()
	{
		btncompare1.click();
	}
	
	public void clickcompare2()
	{
		btncompare2.click();
	}
	public void clickcompare()
	{
		btncompare.click();
	}
}

