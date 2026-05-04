package PageObject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import AbstractTestComponent.AbstractComponent;

public class CartPage extends AbstractComponent {
	
	WebDriver driver;
	
	public CartPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css=".cartWrap")
	List<WebElement> cartList;
	
	By waitForCartProductList = By.xpath("//h1[text()='My Cart']");
	
	
	public List<WebElement> getCartOrderList()
	{
		waitForElementToAppear(waitForCartProductList);
		return cartList;
	}
	
	public CheckoutPage verifyAndCheckoutOrder(String productNeeded)
	{
		for(int j=0;j<cartList.size();j++)
		{
			WebElement cartProduct = cartList.get(j);
			String cartProductName = cartProduct.findElement(By.cssSelector(".cartSection h3")).getText();
			
			if(cartProductName.equalsIgnoreCase(productNeeded))
			{
				driver.findElement(By.cssSelector(".cartSection button:first-of-type")).click();
			}
		}
		CheckoutPage checkoutPage = new CheckoutPage(driver);
		return checkoutPage;
		
	}

}
