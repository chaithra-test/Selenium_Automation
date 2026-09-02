package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest{
	
	@Test
	public void testLogin() {
		System.out.println("SUCCESS2");
		LoginPage login = new LoginPage(driver);
	//	login.clicknext();
		
	//	login.enterUsername("chaithrag84@gmail.com");
	//	login.enterpassword("Abcd@1234");
	//	login.clickLogin();
		
		
	}

}
