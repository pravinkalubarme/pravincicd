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

public class StandAloneTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		String productName = "ZARA COAT 3";
		
		// setting up the driver and opening the browser
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		// setting implicit wait and opening the application
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		// opening the application
		driver.get("https://rahulshettyacademy.com/client/");
		// creating an explicit wait object
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		driver.manage().window().maximize();
		// entering the email and password and clicking on login button
		driver.findElement(By.id("userEmail")).sendKeys("pravinkalubarme1150@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Pravin@123");
		driver.findElement(By.id("login")).click();
		Thread.sleep(5000);
		// using explicit wait to wait until the products are visible
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		// using stream to find the product and click on add to cart button
		WebElement prod = products.stream().filter(product -> product.findElement(By.cssSelector("b")).getText().equals("ZARA COAT 3")).findFirst().orElse(null);
		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		// using explicit wait to wait until the toast message is visible and then getting the text of the toast message
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("toast-container")));
		String toastMessage=driver.findElement(By.id("toast-container")).getText();
		System.out.println(toastMessage);
		// using explicit wait to wait until the loader is invisible
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		// clicking on cart button and then getting the list of products in the cart
		WebElement cartButton = driver.findElement(By.cssSelector("[routerlink='/dashboard/cart']"));
		cartButton.click();
		Thread.sleep(5000);
		List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
		
		// using stream to check if the product is present in the cart or not
		Boolean match=cartProducts.stream().anyMatch(cartProduct -> cartProduct.getText().equalsIgnoreCase(productName));
		Assert.assertTrue(match);
		
		// clicking on checkout button
		driver.findElement(By.cssSelector(".totalRow button")).click();	
		
		//driver.findElement(By.cssSelector("[placeholder='Select Country']")).sendKeys("ind");
		
		Actions a = new Actions(driver);
		a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "Ind").build().perform();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
		driver.findElements(By.xpath("//section[contains(@class,\"ta-results\")]//button//span[text()=\" India\"]")).get(0).click();	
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
		System.out.println("orderIdFromList:"+ orderIdFromList);
		System.out.println("Test Completed Successfully");
		driver.close();
		System.out.println("Browser Closed Successfully");

	}
}
