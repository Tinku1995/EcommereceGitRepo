package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import AbstractTestComponent.AbstractComponent;

public class CheckoutPage extends AbstractComponent {
	
	WebDriver driver;
	
	public CheckoutPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css="[placeholder='Select Country']")
	WebElement countryName;
	
	By countryList = By.cssSelector(".list-group");
	
	@FindBy(css=".list-group button:nth-of-type(2)")
	WebElement selectCountryFromList;
	
	@FindBy(css=".action__submit ")
	WebElement placeOrderButton;
		
	public void selectCountry(String EnterCountryName)
	{
		countryName.sendKeys(EnterCountryName);
		waitForElementToAppear(countryList);
		selectCountryFromList.click();
	}
	
	public OrderConfirmationPage placeOrder()
	{
		placeOrderButton.click();
		OrderConfirmationPage orderConfirmationPage = new OrderConfirmationPage(driver);
		return orderConfirmationPage;
	}


}
