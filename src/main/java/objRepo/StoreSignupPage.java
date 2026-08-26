package objRepo;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class StoreSignupPage {
WebDriver driver;
	
	public StoreSignupPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "signin2")
	private WebElement signupLink;
	
	
	@FindBy(id = "sign-username")
	private WebElement usernameField;
	
	public WebElement getUsernameField() {
		return usernameField;
	}
	
	@FindBy(id = "sign-password")
	private WebElement passwordField;
	
	public WebElement getPasswordField() {
		return passwordField;
	}
	
	@FindBy(xpath = "//button[.='Sign up']")
	private WebElement signupButton;
	
	@FindBy(xpath ="(//span[.=\"×\"])[2]")
    private WebElement closeSignupModal;
	
	
	public void toSignup(String username, String password) {
		signupLink.click();
		usernameField.sendKeys(username);
		passwordField.sendKeys(password);
		signupButton.click();
		
		// Handle signup alert
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        //System.out.println("Signup message: " + alert.getText());

        alert.accept();
        closeSignupModal.click();
        
	}
	
}
