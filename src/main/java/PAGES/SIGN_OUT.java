package PAGES;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SIGN_OUT {
	
	WebDriver driver;
	
	@FindBy(xpath = "//a[text()='Sign Out']") WebElement signout;
	@FindBy(xpath = "//i[@class='bi bi-person-circle']") WebElement acc_option;
	
	
public SIGN_OUT (WebDriver driver) { //Constructor
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}

public void logout() {
	
	acc_option.click();
	Actions act = new Actions(driver);
	act.moveToElement(signout);
	act.build().perform();
	signout.click();
	System.out.println("You’ve logged out successfully");
	
}

}
