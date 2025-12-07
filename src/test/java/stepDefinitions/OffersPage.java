package stepDefinitions;

import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pageObjects.OffersPageActios;
import sharedUtils.TestContextSetup;

public class OffersPage {
	String windowhandle;
	TestContextSetup testStp;
	WebDriver driver;
	

	public OffersPage(TestContextSetup testStp) {
		this.testStp = testStp;
		
	}

	@Then("User Searched for same ShortName in offers page to check if product exists")
	public void user_searched_for_same_short_name_in_offers_page_to_check_if_product_exists()
			throws InterruptedException, IOException {
		// Write code here that turns the phrase above into concrete actions
		
		testStp.pgObjMgr.getOfferPageObj().clickOffersPage();

		testStp.utility.switchTotab();

		testStp.pgObjMgr.getOfferPageObj().sendTomString();

		Assert.assertEquals(testStp.productName,
				testStp.baseTest.webdriverManager().findElement(By.xpath("//td[contains(text(),'Tom')]")).getText().trim());
		
		
		
//		testStp.baseTest.webdriverManager().quit();
		
		
	}

	
	@And("Validate the presence of button")
	public void verifyButtonPresence()
	{
		
		
		
	 assertTrue(testStp.pgObjMgr.getCheckOutObj().VerifyPromo());	
	 assertTrue(testStp.pgObjMgr.getCheckOutObj().VerifyPlaceOrder());
		
		
	}
	
}
