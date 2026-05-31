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
import kale.pageObjects.OrdersPage;
import kale.pageObjects.ProductCatalogue;
import reusableComponents.AbstractComponents;

public class SubmitOrderTest extends BaseTest {
	String productName = "ZARA COAT 3";
	String emailId = "pravinkalubarme1150@gmail.com";
	String password = "Pravin@123";
	String orderIdConfirmationPage;

	@Test (groups = {"Smoke"})
	public void submitOrder() throws InterruptedException, IOException {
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
		orderIdConfirmationPage = confirmationPage.getOrderID();
		System.out.println("orderIdConfirmationPage: "+orderIdConfirmationPage);
		System.out.println("Test Completed Successfully");
		System.out.println("Browser Closed Successfully");

	}

	@Test(dependsOnMethods = { "submitOrder" })
	public void verifyProductInOrdersPage() {
		landingPage.login(emailId, password);
		OrdersPage ordersPage = landingPage.gotoOrdersPage();
		Boolean match = ordersPage.verifyOrderIDFromList(orderIdConfirmationPage);
		Assert.assertTrue(match);
	}
}
