package kale;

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
import kale.pageObjects.LandingPage;
import kale.pageObjects.ProductCatalogue;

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
		
		// creating an explicit wait object
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		driver.manage().window().maximize();
		
		// entering the email and password and clicking on login button
		LandingPage landingPage = new LandingPage(driver);
		landingPage.goTo();
		landingPage.login(emailId,password);
		
		ProductCatalogue productCatalogue = new ProductCatalogue(driver);
		List<WebElement> products = productCatalogue.getProducts();
		// using stream to find the product and then clicking on add to cart button
		productCatalogue.addProductToCart(productName);
		productCatalogue.getToastMessage();

		// clicking on cart button and then getting the list of products in the cart
		WebElement cartButton = driver.findElement(By.cssSelector("[routerlink='/dashboard/cart']"));
		cartButton.click();
		Thread.sleep(5000);
		List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));

		// using stream to check if the product is present in the cart or not
		Boolean match = cartProducts.stream()
				.anyMatch(cartProduct -> cartProduct.getText().equalsIgnoreCase(productName));
		Assert.assertTrue(match);

		// clicking on checkout button
		driver.findElement(By.cssSelector(".totalRow button")).click();

		// driver.findElement(By.cssSelector("[placeholder='Select
		// Country']")).sendKeys("ind");

		Actions a = new Actions(driver);
		a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "Ind").build().perform();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
		driver.findElements(By.xpath("//section[contains(@class,\"ta-results\")]//button//span[text()=\" India\"]"))
				.get(0).click();
		driver.findElement(By.cssSelector(".action__submit")).click();
		Thread.sleep(5000);
		String thankYouMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
		System.out.println(thankYouMessage);
		Assert.assertEquals(thankYouMessage, "THANKYOU FOR THE ORDER.");
		String orderID = driver.findElement(By.cssSelector("label.ng-star-inserted")).getText();
		System.out.println(orderID);
		driver.findElement(By.cssSelector(".order-summary button")).click();
		driver.findElement(By.cssSelector("[routerlink*='myorders']")).click();
		String orderIdFromList = driver.findElements(By.cssSelector("app-myorders tbody tr th")).get(0).getText();
		System.out.println("orderIdFromList:" + orderIdFromList);
		System.out.println("Test Completed Successfully");
		driver.close();
		System.out.println("Browser Closed Successfully");

	}
}
