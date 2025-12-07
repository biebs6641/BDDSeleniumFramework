package stepDefinitions;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import pageObjects.HomePage;
import sharedUtils.TestContextSetup;

public class GreenKartStepDefiniton {

	TestContextSetup testStp;
	HomePage hmpgv;
	
	WebDriverWait wait ;
	
	public GreenKartStepDefiniton(TestContextSetup testStp){
	
		this.testStp=testStp;
		
		
	}
	
	

	@When("User Lands on Greenkart Application")
	public void user_lands_on_greenkart_application() {

		System.out.println("reached landing page code");
		
		
	}

	@When("^User Search for (.+) in product page and retrieve the Product name$")
	public void user_search_for_in_product_page_and_retrieve_the_product_name(String string) {
//		hmpgv = new HomePage(testStp.driver);
//		hmpgv.searchForProduct(string);
		testStp.pgObjMgr.getHomePageObj().searchForProduct(string);
		
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		testStp.productName = testStp.pgObjMgr.getHomePageObj().getProductName().split("-")[0].trim();
		System.out.println("product name form 1st page" + testStp.productName);

	}
	
	@Then("User add the item to cart")
	public void addToCart() {
		
		testStp.pgObjMgr.getHomePageObj().AddQuantity();
		testStp.pgObjMgr.getHomePageObj().gotoCartPage();
		
		
	}
	
	
	

}
