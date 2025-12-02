package stepDefinitions;

import java.util.List;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class stepDefiniton {

	
//	@Given("User is on Landing Page")
//	public void user_is_on_landing_page() {
//	    // Write code here that turns the phrase above into concrete actions
//   throw new io.cucumber.java.PendingException();
//	    System.out.println("user landed on page");
//	    
//	}
	
	
	
	@When("user Signup into Application")
	public void user_signup_into_application_with_and_password(List<String> data) {
	    
		System.out.println(data.get(0));
		System.out.println(data.get(1));
		System.out.println(data.get(2));
		
		
	    
	}
	
	@When("user login into Application")
	public void user_login_into_application() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("user logged in page");
	}
	@Then("HomePage is Displayed")
	public void home_page_is_displayed() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("Home Page is Displayed");
	}
	@And("Search Bar is displayed")
	public void search_bar_is_displayed() {
	    // Write code here that turns the phrase above into concrete actions
	   
		System.out.println("Search Bar is displayed");
	}
	
	
	@When("^user login into Application with (.+) and password (.+)$")
	public void user_login_into_application_with_and_password(String username, String password) {
	    // Write code here that turns the phrase above into concrete actions
	   System.out.println(username+" and password is "+password);
	}
	
	
	
}
