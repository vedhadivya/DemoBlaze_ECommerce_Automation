package objRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class StorePlaceOrderPage {
	WebDriver driver;
	public StorePlaceOrderPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "name")
	private WebElement nameTf;
	
	@FindBy(id = "country")
	private WebElement countryTf;
	
	@FindBy(id = "city")
	private WebElement cityTf;
	
	@FindBy(id = "card")
	private WebElement cardTf;
	
	@FindBy(id = "month")
	private WebElement monthTf;
	
	@FindBy(id = "year")
	private WebElement yearTf;
	
	@FindBy(xpath = "//button[.='Purchase']")
	private WebElement purchaseButton;
	
	public WebElement getNameTf() {
		return nameTf;
	}
	
	public WebElement getCountryTf() {
		return countryTf;
	}
	
	public WebElement getCity() {
		return cityTf;
	}
	
	public WebElement getCard() {
		return cardTf;
	}
	
	public WebElement getMonth() {
		return monthTf;
	}
	
	public WebElement getYear() {
		return yearTf;
	}
	
	public void toPlaceOrder(String name, String country, String city, String card, String month, String year) {
		nameTf.sendKeys(name);
		countryTf.sendKeys(country);
		cityTf.sendKeys(city);
		cardTf.sendKeys(card);
		monthTf.sendKeys(month);
		yearTf.sendKeys(year);
		purchaseButton.click();
		
	}
	

}
