package stepDefinitions;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import sharedUtils.ReportGenerator;
import sharedUtils.TestContextSetup;

public class hooks {

	TestContextSetup i;
	
	public hooks(TestContextSetup i) {this.i = i;
		// TODO Auto-generated constructor stub
	}
	
	@After
	public void TearDown() {
		System.out.println("After called at end");
		
		
		
		
		try {
			i.baseTest.webdriverManager().quit();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		ReportGenerator.generateReport();
		
	}
	
	
	
}
