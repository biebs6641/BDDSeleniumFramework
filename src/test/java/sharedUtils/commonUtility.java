package sharedUtils;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;

public class commonUtility {
WebDriver driver;

public commonUtility(WebDriver driver) {
	// TODO Auto-generated constructor stu
	System.out.println("Utility class initiliazed");
	this.driver = driver;
}
	
	
	
	
	
	public void switchTotab() {
		String windowhandle = driver.getWindowHandle();
		Set<String> windows = driver.getWindowHandles();

		Iterator<String> i1 = windows.iterator();

		System.out.println("First window Id" + i1.next());

		driver.switchTo().window(i1.next());
	}
}
