package objRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class StoreLoginPage {
	WebDriver driver;

	public StoreLoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(linkText = "Log in")
	private WebElement loginLink;

	@FindBy(id = "loginusername")
	private WebElement unTf;

	@FindBy(id = "loginpassword")
	private WebElement pwd;

	@FindBy(xpath = "//button[@onclick='logIn()']")
	private WebElement loginButton;

	public WebElement getPwd() {
		return pwd;
	}

	public WebElement getUn() {
		return unTf;
	}

	public WebElement getLoginLink() {
		return loginLink;
	}

	public WebElement getUnTf() {
		return unTf;
	}

	public WebElement getLoginButton() {
		return loginButton;
	}

	public void toLogin(String username, String password) {
		loginLink.click();
		unTf.sendKeys(username);
		pwd.sendKeys(password);
		loginButton.click();	
	}

}
