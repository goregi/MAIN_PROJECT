package PAGES;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SEARCH {
	
	WebDriver driver;
	
	@FindBy(xpath = "//input[@type='search']") WebElement search;
	@FindBy(xpath = "//a[text()='K9-BD-01']") WebElement dog;
	@FindBy(xpath = "//a[text()='EST-7']") WebElement puppy;
	@FindBy(xpath = "//a[text()='Add to Cart']") WebElement add_to_cart;
	@FindBy(xpath = "//td[@align='left']") WebElement puppy_name;
	
	
	
	
	
	
	public SEARCH(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	

	
	public void search_func(String content) throws InterruptedException {
		
		search.sendKeys(content);
		search.submit();
		Thread.sleep(2000);
		dog.click();
		puppy.click();
		driver.navigate().back();
		add_to_cart.click();
		System.out.println(puppy_name.getText());		
		
	}
	
     public String msg_read() {
		
		return puppy_name.getText();
		
	}
	

}
