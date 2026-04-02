package Tests;

import org.testng.SkipException;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest2 extends BaseTest {

	@Test
	public void logintest1() {
		LoginPage loginpage = new LoginPage(page);
		HomePage homepage = new HomePage(page);
		
		
		
		test.info("Navigating to Login page ");
		loginpage.navigate();
		test.info("Adding Username ..!");
		loginpage.addUsername("Admin");
		test.info("Adding Password ...!");
		loginpage.addPassword("admin123");
		test.info("Clicking on Login Button  ");
		loginpage.clickLoginButton();
		// Or use the below
		// loginpage.login("Admin", "admin123");
		test.info("Checking Homepage...!!" );
		homepage.clickTimeLink();
		
		test.info("All Steps Completed..");
	}
    @Test
	public void logintest2() {
		test.skip("Skipping all the methods ...!!!");
		
		throw new SkipException("Skipping this test ");
	}
    @Test
    public void logintest3() {
		LoginPage loginpage = new LoginPage(page);
	//	HomePage homepage = new HomePage(page);
		
		
		
		test.info("Navigating to Login page ");
		loginpage.navigate();
		test.info("Adding Username ..!");
		loginpage.addUsername("Admin");
		test.info("Adding Password ...!");
		loginpage.addPassword("admin123");
		test.info("Clicking on Login Button  ");
		loginpage.clickLoginButton();
		// Or use the below
		// loginpage.login("Admin", "admin123");
		test.info("Checking Homepage...!!" );
		//homepage.clickTimeLink();
		
		test.info("All Steps Completed..");
	}
	
}
