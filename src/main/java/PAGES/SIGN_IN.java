package PAGES;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SIGN_IN {
	
	WebDriver driver;
	
	
	@FindBy(xpath = "//a[text()='Sign In']") WebElement Si_In;
	@FindBy(xpath = "//input[@id='username']//self::input") WebElement Username;
	@FindBy(xpath = "//input[@type='password']") WebElement Password;
	@FindBy(xpath = "//button[text()='Login']") WebElement Lgoin;
	@FindBy(xpath = "//div[@class='text-end pb-2']") WebElement Login_success;
	
	
	
	public SIGN_IN (WebDriver driver) { //Constructor
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	public void S_I() {
		
		Si_In.click();
		
	}
	
	public void  Username_enter(String name) {
	
		Username.clear();
		Username.sendKeys(name);
	}

	public void  Pass_enter(String name) {
		
		Password.clear();
		Password.sendKeys(name);
	}

	public void  login_click() {
		
		Lgoin.click();	
	
	}
	
	public String msg_read() {
		return Login_success.getText();
		
	}
	
}
