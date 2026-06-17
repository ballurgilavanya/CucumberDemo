package pageObjects;




import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.ui.Select;

public class HomePage extends BasePage{
	
	public HomePage(WebDriver driver)
	{
		super(driver);
	}
	@FindBy(xpath="//a[text()='Qafox.com']")
	WebElement homeTitle;
	
	//@FindBy(xpath="//*[@id=\"top-links\"]/ul/li[2]/a/span[1]")  //a[normalize-space()='Login']
	@FindBy(xpath="//span[normalize-space()='My Account']")
	WebElement lnkMyAccount;
	
	@FindBy(xpath="//*[@id=\"top-links\"]/ul/li[2]/ul/li[1]/a")
	WebElement lnkRegister;

	@FindBy(linkText = "Login")   
	WebElement lnkLogin;
	
	@FindBy(linkText ="Tablets")
	WebElement lnkTablet;
	
	@FindBy(linkText = "Cameras")
	WebElement lnkCamera;
	
	@FindBy(xpath="//*[@id=\"menu\"]/div[2]/ul/li[6]/a")
	WebElement lnkPhonePDA;
	
	@FindBy(xpath="//a[text()='Software']")
	WebElement lnkSoftware;
	
	@FindBy(xpath="//a[normalize-space()='Desktops']")
	WebElement lnkDesktop;
	
	@FindBy(xpath="//a[normalize-space()='Laptops & Notebooks']")
	WebElement laptotNotebook;
	
	public String getHomePageTitle()
	{
		return homeTitle.getText();
	}
	
	public void clickMyAccount()
	{
		lnkMyAccount.click();
	}
	
	public void clickRegister()
	{
		lnkRegister.click();
	}
	
	public void clickLogin()
	{
		lnkLogin.click();
		
	}
	
	public void clickTablets()
	{
		lnkTablet.click();
	}
	
	public void linkTabletExists()
	{
		if(lnkTablet.isDisplayed()) {
			System.out.println("tablet link is displayed");
			
		}
		else
		{
			System.out.println("tablet link is not displayed");
		}
	}
	
	public void clickcameras()
	{
		lnkCamera.click();
	}
	
	public void linkCameraExists()
	{
		if(lnkCamera.isDisplayed()) {
			System.out.println("camera link is displayed");
			
		}
		else
		{
			System.out.println("camera link is not displayed");
		}
	}
	
	public void linkPhonePDAExists()
	{
		if(lnkPhonePDA.isDisplayed()) {
			System.out.println("PhonePDA isdisplayed");
		}
		else
		{
			System.out.println("PhonePDA is not displayed");
		}
	}
	
	public void clickPhonePDA()
	{
		lnkPhonePDA.click();
	}
	
	public void linkSoftwareExists()
	{
		if(lnkSoftware.isDisplayed()) {
			System.out.println("Software link is displayed");
		}
		else
		{
			System.out.println("Software link is not displayed");
		}
	}
	
	public void clickSoftware()
	{
		lnkSoftware.click();
	}
	
	public void howerDesktop()
	{
		
		//Actions action=new Actions(driver);
		//action.moveToElement(lnkDesktop).perform();
		lnkDesktop.click();
	}
	
	public void clicklaptopNotebook()
	{
		laptotNotebook.click();
	}
}
