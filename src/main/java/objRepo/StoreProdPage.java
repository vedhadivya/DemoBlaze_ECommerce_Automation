package objRepo;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class StoreProdPage {
	
	WebDriver driver;
	
	//create constructor
	public StoreProdPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);	
	}
	
	@FindBy(className = "name")
	private WebElement prodName;

//	public WebElement getProdName() {
//		return prodName;
//	}
	
	public String getProductName() {
		return prodName.getText();
	}
	
	@FindBy(xpath = "//a[.='Add to cart']")
	private WebElement addToCartBn;
	
	public WebElement getAddToCartBn() {
		return addToCartBn;
	}
	
	public void addToCart() {
		addToCartBn.click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		alert.accept();
	}
	
	

}
