package PAGES;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class MY_ORDERS {
	
	WebDriver driver;

		
		@FindBy(xpath = "//a[text()='My Orders']") WebElement My_orders;
		@FindBy(xpath = "//h3[text()='My Orders']") WebElement myordersdisplay;
		
		
		
		public MY_ORDERS (WebDriver driver) { //Constructor
			
			this.driver=driver;
			PageFactory.initElements(driver, this);		
		}
		
		public void view_order() {
						
			My_orders.click();}
		
		public void Take_Screenshot() throws IOException {			
		
			File a =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);		
			org.openqa.selenium.io.FileHandler.copy(a,  new File(".//MyOrders//image.png"));
			
		}
		
		public String display () {
			
			return myordersdisplay.getText();
		}
}


