package stepDefinitions;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.LandingPage;
import pageObjects.OffersPage;
import pageObjects.PageObjectManager;
import utils.TestContextSetup;

public class OfferspageStepDefinition {
	
public TestContextSetup testContextSetup;
public String offersProductName;
	
	public OfferspageStepDefinition(TestContextSetup testContextSetup) {
		
		this.testContextSetup=testContextSetup;
	}

	
	@Then("User searched for {string} Shortname in offers page") 
	public void user_searched_for_shortname_in_offers_page(String shortName) {
		
		switchToWindow();
		OffersPage offersPage=testContextSetup.pageObjectManager.getOffersPage();
		offersPage.SearchProduct(shortName);
		offersPage.GetOfferProductname();
		System.out.println(offersProductName);
	
	    
	}
	
	public void switchToWindow(){
		LandingPage landingPage=testContextSetup.pageObjectManager.getLandingPage();
		landingPage.getTopDeal();
		testContextSetup.genericUtils.SwitchWindowtoChild();
		
	}
	@Then("validate product name in offers page matches with Landing Page")
	public void validate_product_name_in_offers_page_matches_with_landing_page() {
	    
		Assert.assertEquals(offersProductName,testContextSetup.landingProductName);
	}

}
