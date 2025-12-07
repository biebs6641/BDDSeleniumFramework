package sharedUtils;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

import pageObjects.pageObjectmanager;
import stepDefinitions.hooks;

public class TestContextSetup {

	
	public String productName;
	public pageObjectmanager pgObjMgr;
	public BaseTest baseTest;
	public commonUtility utility;
	public hooks hooks;

	public TestContextSetup() throws IOException {
		System.out.println("First ContextSetup gets initialized");
		baseTest = new BaseTest();
		pgObjMgr = new pageObjectmanager(baseTest.webdriverManager());
		utility = new commonUtility(baseTest.webdriverManager());
		
		
		
		
	}
}
