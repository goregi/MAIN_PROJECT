package PAGES;


import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SIGN_UP {
	
	WebDriver driver;
	WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(20));
	
	
	
	
	@FindBy(xpath = "//a[text()='Sign Up']") WebElement Sign_up_button;
	@FindBy(xpath = "//input[@name='username']") WebElement User_ID;
	@FindBy(xpath = "//input[@name='password']") WebElement New_pswd;
	@FindBy(xpath = "//input[@name='repeatedPassword']") WebElement Confm_pswd;
	
	@FindBy(xpath = "//input[@name='firstName']") WebElement First_name;
	@FindBy(xpath = "//input[@name='lastName']") WebElement Last_name;
	@FindBy(xpath = "//input[@name='email']") WebElement email;
	@FindBy(xpath = "//input[@name='phone']") WebElement Phone;
	@FindBy(xpath = "//input[@name='address1']") WebElement address1;
	@FindBy(xpath = "//input[@name='address2']") WebElement address2;
	@FindBy(xpath = "//input[@name='city']") WebElement City;
	@FindBy(xpath = "//input[@name='state']") WebElement State;
	@FindBy(xpath = "//input[@name='zip']") WebElement Zip;
	@FindBy(xpath = "//input[@name='country']") WebElement Country;
	
	@FindBy(xpath = "//select[@name='languagePreference']") WebElement Lan_preferance;
	@FindBy(xpath = "//select[@name='favouriteCategoryId']") WebElement favourite_category;
	@FindBy(xpath = "//input[@name='listOption']") WebElement Enable_my_list;
	@FindBy(xpath = "//input[@name='bannerOption']") WebElement Enable_my_banner;
	
	@FindBy(xpath = "//button[text()='Save Account Information']") WebElement Save_acct_information;
	
	public SIGN_UP (WebDriver driver) { //Constructor
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	
	public void  click_sign_up() {
		
		Sign_up_button.click();
	}
	
	public void User_Information(String name,String value) {
		
		User_ID.sendKeys(name);
		New_pswd.sendKeys(value);
		Confm_pswd.sendKeys(value);
			
	}
	
	public void First_name (String name) {
		
		First_name.sendKeys(name);
		
	}
	
	public void last_name(String name) {
		Last_name.sendKeys(name);
		
	}
	
	public void email_enter (String email_id) {
		
		email.sendKeys(email_id);
		
	}
	
	public void Phone(String num) {
		
		Phone.sendKeys(num);
		
	}
	
	public void add_enter(String addr1 ,String add2) {
		
		address1.sendKeys(addr1);
		address2.sendKeys(add2);
			
	}
	
	public void city_enter(String name) {
		
		City.sendKeys(name);
		
	}
	
	public void state_enter(String name) {
		State.sendKeys(name);
		
	}
	
	public void zip_enter(String num) {
		
		Zip.sendKeys(num);
	}
	
	public void country_enter(String name) {
		
		Country.sendKeys(name);
		
	}
		
	
	public void Select_language (String name) {
		
		Select s= new Select(Lan_preferance);			
	    s.selectByVisibleText(name);
		
		
	}
	
	public void Fav_catogory(String name) {
		
		Select s= new Select(favourite_category);		
	    s.selectByVisibleText(name);
				
	}
	
	public void Enable() {
		
		Enable_my_list.click();
		Enable_my_banner.click();
		
	}
	
	public void click_save() {
		
		Save_acct_information.click();		
	}

}
