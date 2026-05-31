package tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import TestComponents.BaseTest;
import kale.pageObjects.CartPage;
import kale.pageObjects.CheckoutPage;
import kale.pageObjects.ConfirmationPage;
import kale.pageObjects.ProductCatalogue;

public class ErrorValidationsTest extends BaseTest {
	String validemailId = "pravinkalubarme1150@gmail.com";
	String invalidEmailId = "pravinkalubarme11501@gmail.com";
	String validPassword = "Pravin@123";
	String invalidPassword = "Pravin123";

	@Test (groups = {"ErrorHandling", "Smoke"})
	public void verifyErrorMessageForInvalidCredentails() throws InterruptedException, IOException {
		// defining the product name, email id and password as variables
		landingPage.login(invalidEmailId, validPassword);
		String errorMessage = landingPage.getErrorToastMessage();
		Assert.assertEquals(errorMessage, "Incorrect email or password.");
		Assert.assertTrue(errorMessage.contains("Incorrect email or password"));
	}
	
	@Test (groups = {"ErrorHandling"})
	public void verifyErrorMessageForInvalidPassword() throws InterruptedException, IOException {
		// defining the product name, email id and password as variables
		landingPage.login(validemailId, invalidPassword);
		String errorMessage = landingPage.getErrorToastMessage();
		Assert.assertEquals(errorMessage, "Incorrect email or password.");
		Assert.assertTrue(errorMessage.contains("Incorrect email or password"));
	}
	
	@Test(groups = {"ErrorHandling"})
	public void verifyErrorMessageForInvalidEmailID() throws InterruptedException, IOException {
		// defining the product name, email id and password as variables
		landingPage.login(invalidEmailId, invalidPassword);
		String errorMessage = landingPage.getErrorToastMessage();
		Assert.assertEquals(errorMessage, "Incorrect email or password.");
		Assert.assertTrue(errorMessage.contains("Incorrect email or password"));
	}
	
	@Test
	public void productErrorValidation() throws InterruptedException, IOException {
		// defining the product name, email id and password as variables
		String productName = "ZARA COAT 3";
		ProductCatalogue productCatalogue = landingPage.login(validemailId, validPassword);
		productCatalogue.addProductToCart(productName);
		CartPage cartPage = productCatalogue.gotoCartPage();
		Boolean match = cartPage.verifyProductDislayedInCart("ZARA COAT 35");
		Assert.assertFalse(match);
	}
}

