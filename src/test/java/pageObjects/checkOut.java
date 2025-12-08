package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class checkOut {

	WebDriver driver;
	public checkOut(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver =driver;
	}
	
	By promo = By.cssSelector(".promoBtn");
	By plaeOrder = By.xpath("//button[text()='Place Order']");
	
	
	public boolean VerifyPromo() {
		
		return driver.findElement(promo).isDisplayed();
	}
	
	
	public boolean VerifyPlaceOrder() {
		return driver.findElement(plaeOrder).isDisplayed();
	}
	
	
}
