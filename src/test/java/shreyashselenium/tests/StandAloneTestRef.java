package shreyashselenium.tests;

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

import io.github.bonigarcia.wdm.WebDriverManager;
import shreyashselenium.pageobjects.LandingPage;
import shreyashselenium.pageobjects.ProductCatalogue;
import shreyashselenium.pageobjects.CartPage;
import shreyashselenium.pageobjects.CheckoutPage;
import shreyashselenium.pageobjects.ConfirmationPage;

public class StandAloneTestRef {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		String productName = "ZARA COAT 3";
		String countryName = "india";
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		//login
		LandingPage landingPage = new LandingPage(driver);
		landingPage.goTo();
		landingPage.loginApplication("shrey1@gmail.com", "Shreyash@2");
		
		//product catalogue
		ProductCatalogue prodCatalogue = new ProductCatalogue(driver);
		List<WebElement> products = prodCatalogue.getProductList();
		prodCatalogue.addProductToCart(productName);
		
		//go  to cart
		prodCatalogue.goToCart();
		
		//check if the product is present in the cart and click on checkout
		CartPage submit = new CartPage(driver);
		Boolean match = submit.VerifyProductDisplay(productName);
		Assert.assertTrue(match);
		submit.CheckOutPage();
		
		
		//check out from the cart and move to confirmation page
		CheckoutPage check = new CheckoutPage(driver);
		check.selectCountry(countryName);
		check.submitOrder();
		
		//Confirmation page
		ConfirmationPage confirm = new ConfirmationPage(driver);
		String confirmMessage = confirm.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		
		driver.close();
	}
	
}