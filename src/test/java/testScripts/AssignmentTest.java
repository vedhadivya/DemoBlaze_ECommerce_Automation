package testScripts;

import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import objRepo.StoreAddToCartPage;
import objRepo.StoreGetConfirmationPage;
import objRepo.StoreHomeProdPage;
import objRepo.StoreLoginPage;
import objRepo.StorePlaceOrderPage;
import objRepo.StoreProdPage;
import objRepo.StoreSignupPage;
import utility.BaseClass;
import utility.ExcelUtil;

public class AssignmentTest extends BaseClass {
	
	@Test
	public void assignmet() throws IOException, InterruptedException {

		// Read Data Using Excel Files
		ExcelUtil ebil = new ExcelUtil();
		String USERNAME = ebil.getData("Sheet1", 1, 0);
		String PASSWORD = ebil.getData("Sheet1", 1, 1);
		
		//Signup using POM
		try {
			StoreSignupPage sp = new StoreSignupPage(driver);
			sp.toSignup(USERNAME, PASSWORD);
		} catch (Exception e) {
			System.out.println("User already exists, proceeding to login.");
		}

		// Logging In Using POM
		StoreLoginPage lp = new StoreLoginPage(driver);
		lp.toLogin(USERNAME, PASSWORD);
		
		Thread.sleep(5000);
		StoreHomeProdPage pp = new StoreHomeProdPage(driver);
		String homePagetext = pp.clickOnRandomProductAndText();
		
		// Wait for product page to load
		Thread.sleep(2000);
		String prodPageText = driver.findElement(By.className("name")).getText();
		System.out.println("Product name on product page: " + prodPageText);
		System.out.println("Product name on home page: " + homePagetext);
		
		Assert.assertEquals(prodPageText, homePagetext, "Product name does not match");
		
		//add product to cart
		StoreProdPage spp = new StoreProdPage(driver);
		spp.addToCart();
		
		
		StoreAddToCartPage acp = new StoreAddToCartPage(driver);
		acp.clickOnCartLink();
		acp.clickOnPlaceOrderButton();
		
		//Read data from properties file for place order
		String NAME = plib.toReadPropData("name");
		String COUNTRY = plib.toReadPropData("country");
		String CITY = plib.toReadPropData("city");
		String CC = plib.toReadPropData("cc");
		String MONTH = plib.toReadPropData("month");
		String YEAR = plib.toReadPropData("year");
		
		
		StorePlaceOrderPage pop = new StorePlaceOrderPage(driver);
		pop.toPlaceOrder(NAME, COUNTRY, CITY, CC, MONTH, YEAR);
		
		StoreGetConfirmationPage gcp = new StoreGetConfirmationPage(driver);
		String text = gcp.getConfirmationText();
		Assert.assertTrue(text.contains("Thank you for your purchase!"),"Order was not placed successfully");

	}

}
