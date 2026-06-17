package stepDefinations;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import factory.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.HomePage;
import pageObjects.TabletsPage;

public class Tablets {
WebDriver driver;
HomePage hp;
TabletsPage tbl;

@Given("User is on NopCommerce Landing Page")
public void user_is_on_nop_commerce_Landing_page() {
	hp=new HomePage(BaseClass.getDriver());
	hp.linkTabletExists();
   
}

@When("user clicks on tablets link")
public void user_clicks_on_tablets_link() {
	
    hp.clickTablets();
}

@Then("user should be redirected to tablets page sccessfully")
public void user_should_be_redirected_to_tablets_page_sccessfully() {
	tbl=new TabletsPage(BaseClass.getDriver());
	tbl.isHeadingDisplayed();
    tbl.selectSortBy("Name (A - Z)");
    tbl.clickproductCompare();
	
}

@When("user clicks on sort by dropdown")
public void user_clicks_on_sort_by_dropdown() {
	tbl=new TabletsPage(BaseClass.getDriver());
	tbl.getDrpoptions();
	
}

}
