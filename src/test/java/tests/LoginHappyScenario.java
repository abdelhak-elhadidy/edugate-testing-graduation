package tests;
 
import org.testng.Assert;
import org.testng.annotations.Test;
 
import pages.HomePage;
import pages.LoginPage;
 
public class LoginHappyScenario extends TestBase {
	HomePage homeObject;
	LoginPage loginObject;
	
	@Test
	public void testLogin_CorrectUsernameAndPassword() throws InterruptedException {
		homeObject = new HomePage(driver);
		loginObject = new LoginPage(driver);
		
		homeObject.openLoginPage();
		
		loginObject.userCanLogin("john@galaxy.edu","asdf1234");
		Thread.sleep(2000);
		Assert.assertEquals(loginObject.loginMessage.getText(), "Teacher Dashboard");
		
		Thread.sleep(1000);
		
		Assert.assertTrue(loginObject.signoutBtn.isDisplayed());
		
		loginObject.userCanSignout();
		
	}
}
 