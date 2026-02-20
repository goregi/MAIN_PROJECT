package PAGES;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CART {
	
	
WebDriver driver;

WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
	
	@FindBy(xpath = "//a[@class='btn btn-success'][1]") WebElement Cart;
	@FindBy(xpath = "//a[text()='Birds']") WebElement Birds_option;
	@FindBy(xpath = "//a[text()='AV-CB-01']") WebElement item_for_shop;
	@FindBy(xpath = "//a[text()='Add to Cart']") WebElement add_to_cart;
	@FindBy(xpath = "//a[text()='Proceed to Checkout']") WebElement Checkout;
	@FindBy(xpath = "//button[text()='Continue']") WebElement Continue;
	@FindBy(xpath = "//button[text()='Confirm']") WebElement Confirm_button;
	@FindBy(xpath = "//p[text()='Thank you, your order has been submitted.']") WebElement order_status;
	@FindBy(xpath = "//h3[text()='Shopping Cart']") WebElement shoppingcartdisplay;
	
		
	
	public CART (WebDriver driver) { //Constructor
		
		this.driver=driver;
		PageFactory.initElements(driver, this);		
	}
	
	
	public void click() {
		
		
		Cart.click();
		
	}
	
	public void purchase () throws InterruptedException {
		
		JavascriptExecutor js =(JavascriptExecutor)driver;
	    Birds_option.click();	
		item_for_shop.click();
		add_to_cart.click();	
		js.executeScript("window.scrollBy(1000,1000)");
		Checkout.click();		
		js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
		Thread.sleep(1000);
		Continue.click();
		js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
		Thread.sleep(1000);
		Confirm_button.click();
		System.out.println(order_status.getText());
	}
					

	

	public String display () {
		
		return shoppingcartdisplay.getText();
	}

	
}
