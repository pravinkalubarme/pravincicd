package tests;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import TestComponents.BaseTest;

import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.github.bonigarcia.wdm.WebDriverManager;
import kale.pageObjects.CartPage;
import kale.pageObjects.CheckoutPage;
import kale.pageObjects.ConfirmationPage;
import kale.pageObjects.LandingPage;
import kale.pageObjects.ProductCatalogue;
import reusableComponents.AbstractComponents;

public class SubmitOrderTest extends BaseTest {

	@Test
	public void submitOrder() throws InterruptedException, IOException {
		// defining the product name, email id and password as variables
		String productName = "ZARA COAT 3";
		String emailId = "pravinkalubarme1150@gmail.com";
		String password = "Pravin@123";

		ProductCatalogue productCatalogue = landingPage.login(emailId, password);
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		CartPage cartPage = productCatalogue.gotoCartPage();
		Boolean match = cartPage.verifyProductDislayedInCart(productName);
		Assert.assertTrue(match);
		CheckoutPage checkoutPage = cartPage.clickCheckout();
		checkoutPage.selectCountry("India");
		ConfirmationPage confirmationPage = checkoutPage.submitOrder();
		String orderConfirmationMessage = confirmationPage.getOrderConfirmationMessage();
		Assert.assertTrue(orderConfirmationMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		driver.close();

//		String orderID = driver.findElement(By.cssSelector("label.ng-star-inserted")).getText();
//		System.out.println(orderID);
//		driver.findElement(By.cssSelector(".order-summary button")).click();
//		driver.findElement(By.cssSelector("[routerlink*='myorders']")).click();
//		String orderIdFromList = driver.findElements(By.cssSelector("app-myorders tbody tr th")).get(0).getText();
//		System.out.println("orderIdFromList:" + orderIdFromList);
		System.out.println("Test Completed Successfully");
		System.out.println("Browser Closed Successfully");

	}
}
