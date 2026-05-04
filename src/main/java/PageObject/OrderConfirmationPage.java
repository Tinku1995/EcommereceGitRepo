package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import AbstractTestComponent.AbstractComponent;

public class OrderConfirmationPage extends AbstractComponent{
	
WebDriver driver;
	
	public OrderConfirmationPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	By textConfirmationAppear = By.cssSelector(".hero-primary");
	
    @FindBy(css=".hero-primary")
    WebElement confirmationText;
	
	public String getConfirmationMessage()
	{
		waitForElementToAppear(textConfirmationAppear);
	    String confirmationMessage = confirmationText.getText();
        System.out.println(confirmationMessage);
        return confirmationMessage;
	}

}
