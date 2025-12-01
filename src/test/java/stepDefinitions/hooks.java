package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class hooks {

	
	@Before("@Admin")
	public void setupDBAdmin() {
		
		System.out.println("______________________Admin user DB got initialized");
	}
	
	@Before("@User")
	public void setupDBuser() {
		
		System.out.println("______________________User DB got initialized");
	}
	
	
	@After("@Admin")
	public void closeDBAdmin() {
		
		System.out.println("______________________Admin user DB got closed");
	}
	
	@After("@User")
	public void closeDBuser() {
		
		System.out.println("______________________User DB got closed");
	}
	
	
	
}
