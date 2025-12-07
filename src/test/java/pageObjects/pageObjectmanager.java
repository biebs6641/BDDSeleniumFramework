package pageObjects;

import org.openqa.selenium.WebDriver;

public class pageObjectmanager {
	
	WebDriver driver;
	HomePage hmpg;
	OffersPageActios offPgobj;
	checkOut checkOut;
	
	public pageObjectmanager(WebDriver driver) {
		// TODO Auto-generated constructor stub
		
		System.out.println("PageObj initilized");
		this.driver = driver;
	}
	
	
	public HomePage getHomePageObj() {
		System.out.println("Home class object initilized");
		hmpg = new HomePage(driver);
		return hmpg;
	}
	
	public OffersPageActios getOfferPageObj() {
		System.out.println("Offers class object initilized");
		offPgobj =  new OffersPageActios(driver);
		
		return offPgobj;
	}
	
	public checkOut getCheckOutObj() {
		
		checkOut = new checkOut(driver);
		return checkOut;
		
	}

}
