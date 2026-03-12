package rajeshvelpula.pageobjects;

import java.util.List;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.testng.Assert;

import rajeshvelpula.AbstractComponents.AbstractComponents;

public class OrdersPage extends AbstractComponents{
	WebDriver driver;

	public OrdersPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	//PageFactory
	
	
	
	
	@FindBy(css=".mb-3")
	List<WebElement> products;
	
	@FindBy(css=".cart h3")
	List<WebElement> productVisible;
	
	
	@FindBy(css="tr td:nth-child(3)")
	List<WebElement> productPresent;
	
	@FindBy(css="[placeholder='Select Country']")
	WebElement selectCountry;
	
	By productsBy = By.cssSelector(".mb-3");
	By addToCart = By.cssSelector(".card-body button:last-of-type");
	By toastMessage = By.cssSelector("#toast-container");
	By spinner = By.cssSelector(".ng-animating");
	By cartPageVisibile = By.cssSelector(".cart h3");
	By checkoutButon = By.cssSelector(".totalRow button");
	
	public List<WebElement> getProductsList() {
		waitForElementToAppear(productsBy);
		return products;
	}
	
	public Boolean verifyProductPresent(String productName) {
		
//		waitForElementToAppear(cartPageVisibile);
		Boolean match = productPresent.stream().anyMatch(cartProduct -> cartProduct.getText().equalsIgnoreCase(productName));
		return match;
	}
	
	
	
	public CheckoutPage clickOncheckout() throws InterruptedException {
		waitForElementToAppear(toastMessage);
		waitForElementToDisappear(spinner);
//		WebElement checkout = presenceOfElementLocated(checkoutButon);
		safeClick(checkoutButon);
		return new CheckoutPage(driver);
		
	}
	
	
	
	
	
	
}
