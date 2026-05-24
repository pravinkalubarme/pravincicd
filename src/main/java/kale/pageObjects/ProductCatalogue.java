package kale.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import reusableComponents.AbstractComponents;

public class ProductCatalogue extends AbstractComponents {

	WebDriver driver;

	public ProductCatalogue(WebDriver driver) {
		super(driver);
		// Constructor for the ProductCatalogue class
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = ".mb-3")
	List<WebElement> products;
	
	@FindBy(css = ".ng-animating")
	WebElement spinner;

	By productsLocator = By.cssSelector(".mb-3");
	By addToCart= By.cssSelector(".card-body button:last-of-type");
	By toasteMessage= By.id("toast-container");
	
	public List<WebElement> getProducts() {
		// Method to return the list of products
		waitForElementToAppear(productsLocator);
		return products;
	}

	public WebElement getProductByName(String productName) {
		// Method to return a product by its name

		WebElement prod = getProducts().stream()
				.filter(product -> product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst()
				.orElse(null);
		return prod;
	}
	
	public void addProductToCart(String productName) {
		// Method to add a product to the cart
		WebElement prod = getProductByName(productName);
		prod.findElement(addToCart).click();
		waitForElementToAppear(toasteMessage);
		waitForElementToDisappear(spinner);
	}
	
	public void getToastMessage() {
		System.out.println("ToastMessage when order is placed: "+ driver.findElement(toasteMessage).getText());
		System.out.println("Doing first change in file");
	}
}
