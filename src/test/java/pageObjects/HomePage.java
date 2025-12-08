package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

	WebDriver driver;
	WebDriverWait wait;

	By Search = By.xpath("//input[@type='search']");
	By productName = By.xpath("//h4[@class='product-name']");

	By cartIcon = By.xpath("//a[@class='cart-icon']");
	By cartButton = By.xpath("//button[text()='PROCEED TO CHECKOUT']");
	By addQunatity = By.xpath("//a[@class='increment']");
	By cartPageElem = By.xpath("//b[normalize-space()='Discount :']");

	public HomePage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		System.out.println("HomePage initialized");
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(5000));
	}

	public void searchForProduct(String string) {
		driver.findElement(Search).sendKeys(string);
	}

	public String getProductName() {
		return driver.findElement(productName).getText();
	}

	public void AddQuantity() {

		driver.findElement(addQunatity).click();
		driver.findElement(By.xpath("//button[text()='ADD TO CART']")).click();

	}

	public void gotoCartPage() {

		
		driver.findElement(cartIcon).click();
		driver.findElement(cartButton).click();
		
//		try {
//			Thread.sleep(5000);
//		} catch (InterruptedException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		wait.until(ExpectedConditions.visibilityOf());
		wait.until(ExpectedConditions.visibilityOfElementLocated(cartPageElem));

	}

}
