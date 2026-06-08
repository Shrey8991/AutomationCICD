package shreyashselenium.tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import shreyashselenium.pageobjects.LandingPage;
import shreyashselenium.pageobjects.OrderPage;
import shreyashselenium.pageobjects.ProductCatalogue;
import shreyashselenium.TestComponents.BaseTest;
import shreyashselenium.pageobjects.CartPage;
import shreyashselenium.pageobjects.CheckoutPage;
import shreyashselenium.pageobjects.ConfirmationPage;

public class SubmitOrderTest extends BaseTest{
	
	String productName = "ZARA COAT 3";
	
	@Test(dataProvider = "getData", groups = {"Purchase"})
	public void SubmitOrder(HashMap<String, String> input) throws IOException, InterruptedException {
		
		String countryName = "india";
		//login (Landing page)
		//LandingPage landingPage = launchApplication(); //this won't be reqd since @BeforeMethod
		ProductCatalogue prodCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));
		
		//product catalogue
		List<WebElement> products = prodCatalogue.getProductList();
		prodCatalogue.addProductToCart(input.get("product"));
		
		//go  to cart
		CartPage cart = prodCatalogue.goToCart();
		
		//Cart Page (check if the product is present in the cart and click on checkout) 
		Boolean match = cart.VerifyProductDisplay(input.get("product"));
		Assert.assertTrue(match);
		CheckoutPage check  = cart.CheckOutPage();
		
		
		//Checkout Page (check out from the cart and move to confirmation page)
		check.selectCountry(countryName);
		ConfirmationPage confirm = check.submitOrder();
		
		//Confirmation page 
		String confirmMessage = confirm.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		
	}
	
	@Test(dependsOnMethods= {"SubmitOrder"})
	public void orderHistoryTest() {
		
		ProductCatalogue prodCatalogue = landingPage.loginApplication("shrey1@gmail.com", "Shreyash@2");
		OrderPage orderPage = prodCatalogue.goToOrders();
		
		Assert.assertTrue(orderPage.VerifyOrderDisplay(productName));
	}
	
	
	
	
	
	@DataProvider
	public Object[][] getData() throws IOException
	{

		
		List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir") + "//src//test//java//shreyashselenium//data//PurchaseOrder.json");
		return new Object[][]  {{data.get(0)}, {data.get(1)}, {data.get(2)}, {data.get(3)} };
		
	}
	
	
	
	
//	  @DataProvider
//	  public Object[][] getData()
//	  {
//	    return new Object[][]  {{"anshika@gmail.com","Iamking@000","ZARA COAT 3"}, {"shetty@gmail.com","Iamking@000","ADIDAS ORIGINAL" } };
//	    
//	  }
	
//	  @DataProvider
//	  public Object[][] getData()
//	  {
	//	HashMap<String,String> map = new HashMap<String,String>();
	//	map.put("email", "anshika@gmail.com");
	//	map.put("password", "Iamking@000");
	//	map.put("product", "ZARA COAT 3");
	//	
	//	HashMap<String,String> map1 = new HashMap<String,String>();
	//	map1.put("email", "shetty@gmail.com");
	//	map1.put("password", "Iamking@000");
	//	map1.put("product", "ADIDAS ORIGINAL");
	//  return new Object[][]  {{map1}, {map2} };
	//}
}