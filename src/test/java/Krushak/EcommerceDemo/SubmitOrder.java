package Krushak.EcommerceDemo;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import BaseTestComponents.BaseTest;
import PageObject.CartPage;
import PageObject.CheckoutPage;
import PageObject.LandingPage;
import PageObject.OrderConfirmationPage;
import PageObject.ProductCatelouge;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.*;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SubmitOrder extends BaseTest {

	@Test(dataProvider="getData")
	public void submitOrderTest(HashMap<String,String>input) throws IOException {

		String productNeeded = "ADIDAS ORIGINAL";

		ProductCatelouge productCatelouge = landingPage.loginToApplication(input.get("username"), input.get("password"));

		List<WebElement> products = productCatelouge.getPorductList();
		productCatelouge.addProductToCart(productNeeded);
		CartPage cartPage = productCatelouge.goToCartPage();

		List<WebElement> cartList = cartPage.getCartOrderList();
		CheckoutPage checkoutPage = cartPage.verifyAndCheckoutOrder(productNeeded);
		
		checkoutPage.selectCountry("India");
		OrderConfirmationPage orderConfirmationPage = checkoutPage.placeOrder();

		String orderConfirmationMessage = orderConfirmationPage.getConfirmationMessage();
		Assert.assertEquals(orderConfirmationMessage, "THANKYOU FOR THE ORDER.");

     }
	
	@DataProvider
	public Object[][] getData() throws IOException
	{
		List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir")+ "\\src\\test\\java\\Data\\PurchaseOrder.json");
		
		return new Object[][]{{data.get(0)},{data.get(1)}};
		
	}
	
//	return new Object[][] {{"krushak@mailinator.com","Krushak@12345"},
//		{"krushak.ingle@mailinator.com","Krushak@12345"}};
	
//	HashMap<String, String> map = new HashMap<String,String>();
//	map.put("username", "krushak@mailinator.com");
//	map.put("password", "Krushak@12345");
//	
//	HashMap<String, String> map1 = new HashMap<String,String>();
//	map1.put("username", "krushak.ingle@mailinator.com");
//	map1.put("password", "Krushak@12345");

}
