package rajeshvelpula.pageobjects;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import rajeshvelpula.TestComponents.BaseTest;
import rajeshvelpula.TestComponents.Retry;

public class ErrorMessageTest extends BaseTest{
	
	@Test(groups= {"ErrorHandling"}, retryAnalyzer=Retry.class)
	public void LoginErrorTest() throws IOException, InterruptedException{
		// TODO Auto-generated method stub
		
		landingpage.loginToApplication("oktauser005@gmail.com", "Yashna@202508");
		Assert.assertEquals("Incorrect email or password.", landingpage.getErrorMessage());
		tearDown();

	}
	@Test
	public void ProdcutErrorTest() throws IOException, InterruptedException{
		// TODO Auto-generated method stub
		String productName = "ZARA COAT 3";
		
		ProductCatalog productcatalog = landingpage.loginToApplication("oktauser004@gmail.com", "Yashna@202508");
		
		productcatalog.getProductsList();		
		productcatalog.getProductName(productName);
		productcatalog.addProductToCart(productName);
		CartPage cartPage = productcatalog.goToCartpage();
		
		Boolean match = cartPage.verifyProduct("ZARA COAT 33");
		Assert.assertFalse(match);
	}
	

}
