package TEST;

import static org.testng.Assert.assertTrue;
import java.io.IOException;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;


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
				
		String Expected= "JPetStore Demo";
		org.testng.Assert.assertEquals(driver.getTitle(),Expected,"Incorrect page"); //Hard assertions
			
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
		
		SoftAssert s= new SoftAssert();    //Soft assertion
		String expected ="Welcome Gopika!";
		s.assertEquals(s_n.msg_read(),expected,"Not logged to the expected account");
		s.assertAll();
		
				
}

@Test (priority = 2)
	public void Search() throws InterruptedException {
	
		driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
		
		test = extent.createTest("SEARCH");
		SEARCH s = new SEARCH(driver);
		
		s.search_func("dog");
		String Expected ="Male Adult Bulldog";
		org.testng.Assert.assertEquals(s.msg_read(),Expected,"Item could not be added to cart"); //Hard assertion
			
}

@Test (priority = 3)
	public void Cart() throws InterruptedException {
	
		driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
	
		test = extent.createTest("CART");
		CART c = new CART(driver);
		c.click();	
		
		String Expected ="Shopping Cart";
		org.testng.Assert.assertEquals(c.display(),Expected,"Cart page not active.");//Hard assertion
		c.purchase();
}

@Test (priority = 4)
	public void Orders() throws InterruptedException, IOException {
	
		driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
	
		test = extent.createTest("MY ORDERS");
		MY_ORDERS o = new MY_ORDERS(driver);
		o.view_order();	
		
		String Expected ="My Orders";
		org.testng.Assert.assertEquals(o.display(),Expected,"Wrong page — My Orders expected");//Hard assertion
		o.Take_Screenshot();	
}


@Test (priority = 5)
	public void MyAccount() throws InterruptedException {
	
		driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
				
		test = extent.createTest("MY ACCOUNT ");
		MY_ACCOUNT ma = new MY_ACCOUNT(driver);
		ma.my_acct_option_select();
		
		String Expected ="Account Information";
		org.testng.Assert.assertEquals(ma.display(),Expected,"Not on My Account page");				
	
}

@Test (priority = 6)
	public void SignOut() throws InterruptedException {
	
		driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
	
		test = extent.createTest("SignOut");
		SIGN_OUT so = new SIGN_OUT(driver);
		so.logout();
		
		Boolean button = so.button_signin().isDisplayed();
		assertTrue(button, "Signout error");
					
}

}
