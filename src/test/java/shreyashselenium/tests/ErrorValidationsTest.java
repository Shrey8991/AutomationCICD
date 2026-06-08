package shreyashselenium.tests;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.sun.net.httpserver.Authenticator.Retry;

import io.github.bonigarcia.wdm.WebDriverManager;
import shreyashselenium.pageobjects.LandingPage;
import shreyashselenium.pageobjects.ProductCatalogue;
import shreyashselenium.TestComponents.BaseTest;
import shreyashselenium.pageobjects.CartPage;
import shreyashselenium.pageobjects.CheckoutPage;
import shreyashselenium.pageobjects.ConfirmationPage;


public class ErrorValidationsTest extends BaseTest{

	
	@Test(groups = {"ErrorHandling"}, retryAnalyzer=shreyashselenium.TestComponents.Retry.class)
	public void LoginErrorValidation() throws IOException, InterruptedException {
		
		String productName = "ZARA COAT 3";
		
		landingPage.loginApplication("shrey1@gmail.com", "Shreyash@3");
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());
	}
	

	@Test
	public void ProductErrorValidation() throws IOException, InterruptedException
	{

		String productName = "ZARA COAT 3";
		ProductCatalogue productCatalogue = landingPage.loginApplication("shrey2@gmail.com", "Shreyash@4");
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		CartPage cartPage = productCatalogue.goToCart();
		Boolean match = cartPage.VerifyProductDisplay("ZARA COAT 33");
		Assert.assertFalse(match);
	}

	
}