package PageObject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import AbstractTestComponent.AbstractComponent;

public class ProductCatelouge extends AbstractComponent {
	
	WebDriver driver;
	
	public ProductCatelouge(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	By productAppearWait = By.cssSelector(".mb-3");
	
	
	@FindBy(css=".mb-3")
	List<WebElement> products;
	
	By productCartMessage = By.id("toast-container");
	
	@FindBy(css=".ng-animating")
	WebElement spinner;
	
	public List<WebElement> getPorductList()
	{
		waitForElementToAppear(productAppearWait);
		return products;
	}
	
	public void addProductToCart(String productNeeded)
	{
		for(int i=0;i<products.size();i++)
		{
			WebElement product = products.get(i);
			String productName = product.findElement(By.tagName("h5")).getText();
			
			if(productName.equalsIgnoreCase(productNeeded))
			{
				product.findElement(By.cssSelector(".card-body button:nth-of-type(2)")).click();
			}
		}
		    waitForElementToAppear(productCartMessage);
			waitForElementToDisappear(spinner);
		
	}


	
	
	
	

}
