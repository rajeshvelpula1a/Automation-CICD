package rajeshvelpula.AbstractComponents;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import rajeshvelpula.pageobjects.CartPage;
import rajeshvelpula.pageobjects.OrdersPage;

public class AbstractComponents {
	WebDriver driver;
	
	public AbstractComponents(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(css="[routerlink*='cart']")
	WebElement clickOnCart;
	
	@FindBy(css="[routerlink*='myorders']")
	WebElement clickOnOrders;
	

	public void waitForElementToAppear(By findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
		
	}
	
	public void waitForWebElementToAppear(WebElement findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(findBy));
		
	}
	
	public void waitForElementToDisappear(By findBy) throws InterruptedException {
		Thread.sleep(1000);
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//		wait.until(ExpectedConditions.invisibilityOfElementLocated(findBy));
	}
	
//	public WebElement presenceOfElementLocated(By findBy) {
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//		return wait.until(ExpectedConditions.presenceOfElementLocated(findBy));
//	}
//
//	public static void safeClick(WebDriver driver, WebElement element) {
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//
//    // Scroll element to center
//		js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);
//
//		try {
//			element.click();  // normal click
//		} catch (Exception e) {
//			js.executeScript("arguments[0].click();", element); // fallback click
//		}
//	}
//	
	public CartPage goToCartpage() {
		clickOnCart.click();
		return new CartPage(driver);
		
	}
	
	public OrdersPage goToOrdersPage() {
		clickOnOrders.click();
		return new OrdersPage(driver);
	}
	

	public WebElement elementToBeClickable(By findBy) {
		return new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.elementToBeClickable(findBy));
	}

	public void safeClick(By locator) {
		WebElement el = elementToBeClickable(locator);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", el);

        try {
            el.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
        }
    }




}
