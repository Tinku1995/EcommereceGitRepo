package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AbstractTestComponent.AbstractComponent;

public class  LandingPage extends AbstractComponent {
	WebDriver driver;
	
	public LandingPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="userEmail")
	WebElement userName;
	
	@FindBy(id="userPassword")
	WebElement userPassword;
	
	@FindBy(css=".login-btn")
	WebElement loginButton;
	
	@FindBy(css=".toast-error")
	WebElement errorMessage;
	
	By failLoginErrorMessage = By.cssSelector(".toast-error");
	
	
	public void launchURL()
	{
		driver.get("https://rahulshettyacademy.com/client");
	}
	
	
	public ProductCatelouge loginToApplication(String email, String password)
	{
		userName.sendKeys(email);
		userPassword.sendKeys(password);
		loginButton.click();
		ProductCatelouge productCatelouge = new ProductCatelouge(driver);
		return productCatelouge;
		
	}
	
	public String getErrorMessage() {
		
		waitForElementToAppear(failLoginErrorMessage);
		String errorMessageText = errorMessage.getText();
		return errorMessageText;
		
		}

}
