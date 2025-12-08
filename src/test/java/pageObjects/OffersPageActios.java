package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OffersPageActios {

	WebDriver driver;

	public OffersPageActios(WebDriver driver) {
		// TODO Auto-generated constructor stub
		System.out.println(" initilized");
		this.driver = driver;
	}

	public void clickOffersPage() {
		driver.findElement(By.xpath("//a[@href='#/offers']")).click();
	}
	
	public void sendTomString() {
		driver.findElement(By.xpath("//input[@type='search']")).sendKeys("Tom");
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
