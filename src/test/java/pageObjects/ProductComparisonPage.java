package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductComparisonPage extends BasePage{
	public ProductComparisonPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//*[@id=\"content\"]/h1")
	WebElement txtheading;
	
	@FindBy(xpath="//*[@id=\"content\"]/table/tbody[2]/tr/td[2]/a")
	WebElement removeproduct1;
	
	@FindBy(xpath="//*[@id=\"content\"]/table/tbody[2]/tr/td[3]/a")
	WebElement removeproduct2;
	
	@FindBy(xpath="//*[@id=\"product-compare\"]/div[1]")
	WebElement txtnoproduct;
	
	public boolean isheadingDisplayed()
	{
		return txtheading.isDisplayed();
	}

	public String getHeading()
	{
		return txtheading.getText();
	}
	
	public void clickremoveproduct1()
	{
		removeproduct1.click();
	}
	
	public void clickremoveproduct2()
	{
		removeproduct2.click();
	}
	
	public String gettxtnoproduct()
	{
		return txtnoproduct.getText();
	}
}
