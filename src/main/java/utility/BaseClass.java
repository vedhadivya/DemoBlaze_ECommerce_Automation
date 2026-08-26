package utility;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeClass;

public class BaseClass {

	public WebDriver driver;

	public PropUtil plib = new PropUtil();

	@BeforeClass
	public void beforeClass() throws IOException {
		// Read Data Using Properties Files
		String BROWSER = plib.toReadPropData("browser");
		String URL = plib.toReadPropData("url");

		if (BROWSER.equalsIgnoreCase("Chrome")) {
			driver = new ChromeDriver();
		} else {
			driver = new EdgeDriver();
		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get(URL);
	}
}
