package kale.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import reusableComponents.AbstractComponents;

public class CheckoutPage extends AbstractComponents {

	WebDriver driver;
	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = ".action__submit")
	WebElement submitBtn;
	
	@FindBy(css = "[placeholder='Select Country']")
	WebElement countryDropdownSearchBox;
	
	By countryDropdownResults = By.cssSelector(".ta-results") ;
	
	
	@FindBy(xpath = "//section[contains(@class,'ta-results')] //button//span[text()=' India']")	
	WebElement countryDropdownIndiaOption;
	
	public void selectCountry(String countryName) throws InterruptedException {
		Actions a = new Actions(driver);
		a.sendKeys(countryDropdownSearchBox, countryName).build().perform();
		waitForElementBeVisible(countryDropdownResults);
		countryDropdownIndiaOption.click();
	}
	
	public ConfirmationPage submitOrder() {
		submitBtn.click();
		ConfirmationPage confirmationPage = new ConfirmationPage(driver);
		return confirmationPage;
	}
	
}
