package rajeshvelpula.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import rajeshvelpula.AbstractComponents.AbstractComponents;

public class CheckoutPage extends AbstractComponents{
	WebDriver driver;
	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(css="[placeholder='Select Country']")
	WebElement selectCountry;
	
	@FindBy(css=".ta-item:nth-of-type(2)")
	WebElement country;
	
	By results = By.cssSelector(".ta-results");
	By placeorder = By.cssSelector(".action__submit");
	By confirmaPageData = By.cssSelector(".hero-primary");
	
	public void selectCountry(String countryName) {
		Actions a = new Actions(driver);
		a.sendKeys(selectCountry, countryName).build().perform();
		waitForElementToAppear(results);
		country.click();
		
	}
	
	public ConfirmationPage clickOnPlaceOrder() {
//		WebElement placeOrder = presenceOfElementLocated(placeorder);
		safeClick(placeorder);
		waitForElementToAppear(confirmaPageData);
		return new ConfirmationPage(driver);
		
	}
	
	
	
	
	
	

}
