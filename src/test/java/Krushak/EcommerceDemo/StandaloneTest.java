package Krushak.EcommerceDemo;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;

import io.github.bonigarcia.wdm.WebDriverManager;

public class StandaloneTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		String productNeeded = "ADIDAS ORIGINAL";
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/client");
		
		driver.findElement(By.id("userEmail")).sendKeys("krushak@mailinator.com");
		driver.findElement(By.id("userPassword")).sendKeys("Krushak@12345");
		driver.findElement(By.cssSelector(".login-btn")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		
		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		
		for(int i=0;i<products.size();i++)
		{
			WebElement product = products.get(i);
			String productName = product.findElement(By.tagName("h5")).getText();
			
			if(productName.equalsIgnoreCase(productNeeded))
			{
				product.findElement(By.cssSelector(".card-body button:nth-of-type(2)")).click();
			}
			
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("toast-container")));
			wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
			
			driver.findElement(By.cssSelector("[routerlink='/dashboard/cart']")).click();
			
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='My Cart']")));
			
			List<WebElement> cartList = driver.findElements(By.cssSelector(".cartWrap"));
			
			for(int j=0;j<cartList.size();j++)
			{
				WebElement cartProduct = cartList.get(i);
				String cartProductName = cartProduct.findElement(By.cssSelector(".cartSection h3")).getText();
				
				if(cartProductName.equalsIgnoreCase(productNeeded))
				{
					driver.findElement(By.cssSelector(".cartSection button:first-of-type")).click();
				}
			}
			
			WebElement countryName = driver.findElement(By.cssSelector("[placeholder='Select Country']"));
			countryName.sendKeys("India");			
			
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".list-group")));
			
			driver.findElement(By.cssSelector(".list-group button:nth-of-type(2)")).click();
			
			driver.findElement(By.cssSelector(".action__submit ")).click();
			
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".hero-primary")));
			
			String orderConfirmationMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
			System.out.println(orderConfirmationMessage);
		
			Assert.assertEquals(orderConfirmationMessage, "THANKYOU FOR THE ORDER.");
			
			driver.close();
		
		}
		
		
}
}
