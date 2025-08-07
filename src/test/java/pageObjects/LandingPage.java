package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LandingPage {
	
	WebDriver driver;
	public LandingPage(WebDriver driver){
		
		this.driver=driver;
	}
	By searchItem = By.className("search-keyword");
	By productName= By.xpath("//h4[@class='product-name']");
	By topDeal= By.xpath("//a[@class='cart-header-navlink']");
	
	public void GetSearchItem(String name) {
		
		driver.findElement(searchItem).sendKeys(name);
	}
	
	public String GetProductName() {
		
		return driver.findElement(productName).getText();
		
	}
	
	public void getTopDeal() {
		
		driver.findElement(topDeal).click();
	}
	
	
}