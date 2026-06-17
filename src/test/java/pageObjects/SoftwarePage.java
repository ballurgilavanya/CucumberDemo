package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import pageObjects.BasePage;

public class SoftwarePage extends BasePage {
public SoftwarePage(WebDriver driver) {
super(driver);
}

@FindBy(xpath="//*[@id=\"menu\"]/div[2]/ul/li[5]/a")
WebElement softwareTitle;

@FindBy(xpath="//*[@id=\"content\"]/div/div/a")
WebElement btnContinue;

    public String getSoftwareTitle() {
	return softwareTitle.getText();
	
    }
	
    public void clickcontinue()
	{
    	btnContinue.click();
	}
}

