package stepDefinitions;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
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
	
	@AfterStep
	public void afterStepmethod(Scenario scenario) throws WebDriverException, IOException {
		
		
		if(scenario.isFailed()) {
			
			File sourcePath = ((TakesScreenshot)i.baseTest.webdriverManager()).getScreenshotAs(OutputType.FILE);
			
			byte[] fileContent = FileUtils.readFileToByteArray(sourcePath); 
			
			scenario.attach(fileContent, "image/png", "image");
			
		}
		
	}
	
	
	
}
