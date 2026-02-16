package TEST;


import java.io.IOException;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import BASE.BASE;
import PAGES.CART;
import PAGES.MY_ACCOUNT;
import PAGES.MY_ORDERS;
import PAGES.SEARCH;
import PAGES.SIGN_IN;
import PAGES.SIGN_OUT;
import PAGES.SIGN_UP;

public class TEST extends BASE {
	
	
@Test (priority = 0)
	
	public void SignUp() throws InterruptedException {
				
		driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));	
		JavascriptExecutor js =(JavascriptExecutor)driver;
		
		
		SIGN_UP s= new SIGN_UP(driver);
		
		test = extent.createTest("SIGN UP");
		s.click_sign_up();
		s.User_Information("1234Gopika", "Gopika#123");
						
		s.First_name("Gopika");
		s.last_name("Regi");
		s.email_enter("gopikaregi29@gmail.com");
		s.Phone("9961925365");
		s.add_enter("abnmjkikkids", "jmeksllowooo");
		s.city_enter("Kochi");
		s.state_enter("kerala");
		s.zip_enter("123390");
		s.country_enter("India");
				
		js.executeScript("window.scrollBy(1000,1000)");
		s.Select_language("English");
		s.Fav_catogory("Birds");
		s.Enable();
		s.click_save();
							
	}

@Test (priority =1)
	public void SignIn() {
	
		driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
		SIGN_IN s_n= new SIGN_IN(driver);
		test = extent.createTest("SIGN IN");
		
		s_n.S_I();
		s_n.Username_enter("1234Gopika");	
		s_n.Pass_enter("Gopika#123");
		s_n.login_click();
				
}

@Test (priority = 2)
	public void Search() throws InterruptedException {
	
		driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(20));
	
		test = extent.createTest("SEARCH");
		SEARCH s = new SEARCH(driver);
		s.search_func("dog");	
	
}

@Test (priority = 3)
	public void Cart() throws InterruptedException {
	
		driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(20));
	
		test = extent.createTest("CART");
		CART c = new CART(driver);
		c.click();		
}

@Test (priority = 4)
	public void Orders() throws InterruptedException, IOException {
	
		driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(20));
	
		test = extent.createTest("MY ORDERS");
		MY_ORDERS o = new MY_ORDERS(driver);
		o.view_order();	
		o.Take_Screenshot();	
}


@Test (priority = 5)
	public void MyAccount() throws InterruptedException {
	
		driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(20));
				
		test = extent.createTest("MY ACCOUNT ");
		MY_ACCOUNT ma = new MY_ACCOUNT(driver);
		ma.my_acct_option_select();
				
	
}

@Test (priority = 6)
	public void SignOut() throws InterruptedException {
	
		driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(20));
	
		test = extent.createTest("SignOut");
		SIGN_OUT so = new SIGN_OUT(driver);
		so.logout();	
	
}

}
