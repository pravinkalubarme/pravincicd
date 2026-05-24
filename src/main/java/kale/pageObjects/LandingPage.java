package kale.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import reusableComponents.AbstractComponents;

public class LandingPage  {
	WebDriver driver;

	public LandingPage(WebDriver driver) {
		// Initializing the driver and the page factory
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	// Page Factory annotations to locate the elements
	@FindBy(id = "userEmail")
	WebElement usernameTextBox;
	
	@FindBy(id = "userPassword")
	WebElement passwordTextBox;
	
	@FindBy(id = "login")
	WebElement loginBtn;
	
	public void goTo() {
		// Method to navigate to the landing page
		driver.get("https://rahulshettyacademy.com/client/");
	}
	
	public void login (String username, String password) {
		// Method to perform login action
		usernameTextBox.sendKeys(username);
		passwordTextBox.sendKeys(password);
		loginBtn.click();
	}
	


}
