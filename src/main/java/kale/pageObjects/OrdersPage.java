package kale.pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import reusableComponents.AbstractComponents;

public class OrdersPage extends AbstractComponents {
	WebDriver driver;

	public OrdersPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// Page Factory annotations to locate the elements
	@FindBy(css = "app-myorders tbody tr th")
	List<WebElement> orderIdsFromList;

	public Boolean verifyOrderIDFromList(String orderID) {
		// using stream to check if the product is present in the cart or not
		Boolean match = orderIdsFromList.stream()
				.anyMatch(orderIdFromList -> orderIdFromList.getText().equalsIgnoreCase(orderID));
		return match;
	}
}
