package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OffersPage {
	
	public WebDriver driver;
	public OffersPage(WebDriver driver) {
		
		this.driver=driver;
		
	}
	
	By offerSearch=By.xpath("//input[@id='search-field']");
	By produCtName=By.cssSelector("tbody tr td:nth-child(1)");
	
	public void SearchProduct(String name) {
		
		driver.findElement(offerSearch).sendKeys(name);

	}
	
	public String GetOfferProductname() {
		
		return driver.findElement(produCtName).getText();
	

}
}
