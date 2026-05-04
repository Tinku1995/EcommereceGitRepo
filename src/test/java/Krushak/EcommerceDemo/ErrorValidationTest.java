package Krushak.EcommerceDemo;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseTestComponents.BaseTest;
import PageObject.CartPage;
import PageObject.CheckoutPage;
import PageObject.LandingPage;
import PageObject.OrderConfirmationPage;
import PageObject.ProductCatelouge;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ErrorValidationTest extends BaseTest {

	@Test(groups= {"smoke"})
	public void validateUserLogin() throws IOException {

		String productNeeded = "ADIDAS ORIGINAL";
        ProductCatelouge productCatelouge = landingPage.loginToApplication("krushak123@mailinator.com", "Krushak@54321");
        String loginFailErrorMessage = landingPage.getErrorMessage();
        Assert.assertEquals(loginFailErrorMessage, "Incorrect email ror password.");
        
	}
	

}
