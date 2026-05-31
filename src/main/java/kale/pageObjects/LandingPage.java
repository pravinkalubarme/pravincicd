package kale.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import reusableComponents.AbstractComponents;

public class LandingPage extends AbstractComponents {
	WebDriver driver;

	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver= driver;	
		PageFactory.initElements(driver, this);
	}
	
	// Page Factory annotations to locate the elements
	@FindBy(id = "userEmail")
	WebElement usernameTextBox;
	
	@FindBy(id = "userPassword")
	WebElement passwordTextBox;
	
	@FindBy(id = "login")
	WebElement loginBtn;
	
	@FindBy(css= "[class*='flyInOut']")
	WebElement errorToastMessage ;
	
	
	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client/");
	}
	
	public ProductCatalogue login(String username, String password) {
		usernameTextBox.sendKeys(username);
		passwordTextBox.sendKeys(password);
		loginBtn.click();
		ProductCatalogue productCatalogue= new ProductCatalogue(driver);
		return productCatalogue;
	}	
	
	public String getErrorToastMessage() {
		waitForElementBeVisible(errorToastMessage);
		String errorMessage =errorToastMessage.getText();
		return errorMessage;
	}
	
	
}
