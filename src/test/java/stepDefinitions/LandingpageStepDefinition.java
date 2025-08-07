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
import pageObjects.PageObjectManager;
import utils.TestContextSetup;

public class LandingpageStepDefinition {
	
	public TestContextSetup testContextSetup;
	
	public LandingpageStepDefinition(TestContextSetup testContextSetup) {
		
		this.testContextSetup=testContextSetup;
	}

	
	@Given("User is on GreenCart Landing page")
	public void user_is_on_green_cart_landing_page() {
	    
		testContextSetup.testBase.driver.manage().window().maximize();
	}
	@When("User searched with Shortname {string} and extracted actual naame of product")
	public void user_searched_with_shortname_and_extracted_actual_naame_of_product(String shortName) throws InterruptedException {
		LandingPage landingPage= testContextSetup.pageObjectManager.getLandingPage();
		landingPage.GetSearchItem(shortName);
		
		//testContextSetup.driver.findElement(By.className("search-keyword")).sendKeys(shortName);
		Thread.sleep(3000);
		String landingProductName=landingPage.GetProductName().split("-")[0].trim();
		System.out.println(landingProductName + " is landing page productname");
		}

}
