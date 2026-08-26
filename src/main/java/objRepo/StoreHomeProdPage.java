package objRepo;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utility.JavaUtil;

public class StoreHomeProdPage {
	
	WebDriver driver;
	
	public StoreHomeProdPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);		
	}
	
	@FindBy(xpath = "//a[@class='hrefch']")
	private List<WebElement> prods;

	public List<WebElement> getProdNames() {
		return prods;
	}
	
	public String clickOnRandomProductAndText() {
		// Wait for at least one product to be clickable
		By productsLocator = By.xpath("//a[@class='hrefch']");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(productsLocator, 0));
		
		// Get fresh list of elements just before using
		List<WebElement> productsList = driver.findElements(productsLocator);
		
		if (productsList == null || productsList.isEmpty()) {
			throw new RuntimeException("No products found on the page");
		}
		
		JavaUtil jlib = new JavaUtil();
		int randomNumber = jlib.randomNumber(productsList.size());
		
		// Store text before clicking (to avoid stale element)
		String prodText = productsList.get(randomNumber).getText();
		
		// Click to navigate to product page
		productsList.get(randomNumber).click();
		
		return prodText;
	}
	
}
