package objRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class StoreAddToCartPage {
	WebDriver driver;
	
	public StoreAddToCartPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "cartur")
	private WebElement cartLink;
	
	public void clickOnCartLink() {
		cartLink.click();
	}
	
	
	@FindBy(xpath = "//button[.='Place Order']")
	private WebElement placeOrderButton;
	
	public void clickOnPlaceOrderButton() {
		placeOrderButton.click();
	}
	
		
	
	

}
