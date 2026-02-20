package PAGES;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class MY_ACCOUNT {
	
	WebDriver driver;

	
	@FindBy(xpath = "//i[@class='bi bi-person-circle']") WebElement acc_option;
	@FindBy(xpath = "//a[text()='My Account']") WebElement my_account;
	@FindBy(xpath = "//select[@name='favouriteCategoryId']") WebElement favourite_category;
	@FindBy(xpath = "//button[text()='Save Account Information']") WebElement Save_acct_information;
	@FindBy(xpath = "//h3[text()='Account Information']") WebElement myaccountdisplay;
	@FindBy(xpath = "//a[text()='Sign Out']") WebElement signout;
	
	
	public MY_ACCOUNT (WebDriver driver) { //Constructor
		
		this.driver=driver;
		PageFactory.initElements(driver, this);		
	}

	
	
	public void my_acct_option_select() throws InterruptedException {
		
		JavascriptExecutor js =(JavascriptExecutor)driver;
		Actions act = new Actions(driver);
		
		acc_option.click();
		
		act.moveToElement(my_account);
		act.build().perform();
		my_account.click();
		
		js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
		Thread.sleep(1000);
		Select s= new Select(favourite_category);
		Thread.sleep(1000);
		s.selectByVisibleText("Dogs");
		Save_acct_information.click();
		js.executeScript("window.scrollTo(document.body.scrollHeight),0");
		Thread.sleep(1000);
	}
	
	public String display () {
		
		return myaccountdisplay.getText();
	}



}
