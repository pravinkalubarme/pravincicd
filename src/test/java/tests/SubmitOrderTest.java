package tests;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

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

public class SubmitOrderTest {

	public static void main(String[] args) throws InterruptedException {
		// defining the product name, email id and password as variables
		String productName = "ZARA COAT 3";
		String emailId = "pravinkalubarme1150@gmail.com";
		String password = "Pravin@123";
		
		
		// setting up the driver and opening the browser
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		// setting implicit wait and opening the application
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	    
		// creating an object of WebDriverWait class and setting the timeout to 5 seconds
		driver.manage().window().maximize();
		
		// creating an object of LandingPage class and calling the goTo and login methods
		LandingPage landingPage = new LandingPage(driver);
		landingPage.goTo();
		ProductCatalogue productCatalogue = landingPage.login(emailId,password);
		
		// creating an object of ProductCatalogue class and getting the list of products
		List<WebElement> products = productCatalogue.getProductList();

		// using stream to find the product and then clicking on add to cart button
		productCatalogue.addProductToCart(productName);
		System.out.println("Product added to cart successfully");

		// clicking on cart button and then getting the list of products in the cart
		CartPage cartPage= productCatalogue.gotoCartPage();
		
		// creating an object of CartPage class and verifying if the product is displayed in the cart or not
		Boolean match = cartPage.verifyProductDislayedInCart(productName);
		Assert.assertTrue(match);
		
		// clicking on checkout button and then selecting the country and submitting the order
		CheckoutPage checkoutPage = cartPage.clickCheckout();
		checkoutPage.selectCountry("India");
		ConfirmationPage confirmationPage = checkoutPage.submitOrder();
		String orderConfirmationMessage= confirmationPage.getOrderConfirmationMessage();
		System.out.println(orderConfirmationMessage);
		// Assert.assertEquals(orderConfirmationMessage, "THANKYOU FOR THE ORDER.");
		Assert.assertTrue(orderConfirmationMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		
		
//		String orderID = driver.findElement(By.cssSelector("label.ng-star-inserted")).getText();
//		System.out.println(orderID);
//		driver.findElement(By.cssSelector(".order-summary button")).click();
//		driver.findElement(By.cssSelector("[routerlink*='myorders']")).click();
//		String orderIdFromList = driver.findElements(By.cssSelector("app-myorders tbody tr th")).get(0).getText();
//		System.out.println("orderIdFromList:" + orderIdFromList);
		System.out.println("Test Completed Successfully");
		driver.close();
		System.out.println("Browser Closed Successfully");

	}
}
