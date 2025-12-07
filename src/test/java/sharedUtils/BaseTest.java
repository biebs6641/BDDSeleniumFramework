package sharedUtils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	
	WebDriver driver;
	Properties prop;
	FileInputStream fis;
	
	
	public WebDriver webdriverManager() throws IOException {
		System.out.println("webdriver initialized");
		
		fis =  new FileInputStream(System.getProperty("user.dir")+"//src//test//resources/global.properties");
		prop = new Properties();
		prop.load(fis);
		
		if(driver==null) {
			
			if(prop.getProperty("browser").equalsIgnoreCase("chrome")) {
				WebDriverManager.chromedriver().setup();
				ChromeOptions options = new ChromeOptions();
				options.addArguments("--start-maximized");
				driver = new ChromeDriver(options);
			}
			
			driver.get(prop.getProperty("url"));
		}
		
		return driver;
		
	}

}
