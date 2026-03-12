package rajeshvelpula.pageobjects;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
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
import rajeshvelpula.AbstractComponents.AbstractComponents;
import rajeshvelpula.TestComponents.BaseTest;

public class SubmitOrderTest extends BaseTest{

	@Test(dataProvider="getData", groups={"Purchase"})
	public void SubmitOrder(HashMap<String, String> input) throws IOException, InterruptedException{
		// TODO Auto-generated method stub String email, String PassWord, String productName
		
		ProductCatalog productcatalog = landingpage.loginToApplication(input.get("email"), input.get("PassWord"));
		
		productcatalog.getProductsList();		
		productcatalog.getProductName(input.get("productName"));
		productcatalog.addProductToCart(input.get("productName"));
		CartPage cartPage = productcatalog.goToCartpage();
		
		Boolean match = cartPage.verifyProduct(input.get("productName"));
		Assert.assertTrue(match);
		
		CheckoutPage checkoutPage = cartPage.clickOncheckout();
		checkoutPage.selectCountry("india");
		ConfirmationPage confirmationPage = checkoutPage.clickOnPlaceOrder();
		String confirMessage = confirmationPage.confirmationMessage();
		Assert.assertTrue(confirMessage.equalsIgnoreCase("Thankyou for the order."));
		driver.close();


	}
	@Test(dependsOnMethods= {"SubmitOrder"})
	public void OrderHistoryTest(String productName) {
		
		ProductCatalog productcatalog = landingpage.loginToApplication("oktauser006@gmail.com", "Yashna@202508");
		OrdersPage ordersPage = productcatalog.goToOrdersPage();
		Assert.assertTrue(ordersPage.verifyProductPresent(productName));
		
		
		
	}
//	@DataProvider
//	public Object[][] getData() {
//		return new Object[][] {{"oktauser006@gmail.com", "Yashna@202508", "ZARA COAT 3"}, {"velpula@gmail.com", "Yashna@202508", "ADIDAS ORIGINAL"}};
//		
//	}
	
	@DataProvider
	public Object[][] getData() throws IOException{
		
		List<HashMap<String, String>> data = getJasonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\rajeshvelpula\\data\\PurchaseOrder.json");
		return new Object[][] {{data.get(0)}, {data.get(1)}};
		
	}
	
//	HashMap<String, String> map = new HashMap<String, String>();
//	map.put("email", "oktauser006@gmail.com");
//	map.put("PassWord", "Yashna@202508");
//	map.put("productName", "ZARA COAT 3");
//	
//	HashMap<String, String> map1 = new HashMap<String, String>();
//	map1.put("email", "velpula@gmail.com");
//	map1.put("PassWord", "Yashna@202508");
//	map1.put("productName", "ADIDAS ORIGINAL");
	

}
