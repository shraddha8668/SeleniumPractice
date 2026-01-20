package testng;

import org.testng.annotations.Test;

import PageEvent.HomePage;
import PageEvent.LoginPage;

public class LoginTest extends BaseTest {
	
	@Test
	public void  login() {
		HomePage homepage = new HomePage(driver);
		LoginPage loginpage = homepage.clickLogin();
		loginpage.performLogin("admin", "password");
		
	}

}
