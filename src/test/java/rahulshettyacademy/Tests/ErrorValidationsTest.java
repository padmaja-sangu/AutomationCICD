package rahulshettyacademy.Tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.sun.net.httpserver.Authenticator.Retry;

import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;

public class ErrorValidationsTest extends BaseTest {
	
	@Test(groups= {"ErrorHandling"})
	public void LoginErrorValidations() throws IOException, InterruptedException {

		//String productName= "ZARA COAT 3";
		//Sending Username and Pwd
		landingPage.loginApplication("Padmaj@test.com", "Yekshith@2016");
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());	
		
	}
	@Test
	public void ProductErrorValidation() throws InterruptedException {
		String productName= "ZARA COAT 3";
		//Sending Username and Pwd
		ProductCatalogue productCatalogue=landingPage.loginApplication("Padmaja@test.com", "Yekshith@2016");
		
		List<WebElement> products=productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		CartPage cartPage= productCatalogue.goToCartPage();
		
		Boolean match= cartPage.itemsOnCartverifyProductDisplay("ZARA COAT 33"
				+ "");
		Assert.assertFalse(match);
	}
}

	


