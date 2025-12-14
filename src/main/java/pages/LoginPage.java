package pages;
 
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
 
public class LoginPage extends PageBase {
	
	public LoginPage(WebDriver driver) {
		super(driver);
	}
 
	@FindBy(id="email")
	WebElement emailTxt;
	
	@FindBy(id="password")
	WebElement passwordTxt;
	
	@FindBy(css="button[type='submit']")
	WebElement signinBtn;
	
	@FindBy(css="h1.text-4xl.font-semibold.text-foreground.mb-3.tracking-tight")
	public WebElement loginMessage;
	
	@FindBy(css = "button.bg-destructive")
	public WebElement signoutBtn;
	
	
	public void userCanLogin(String email,String password) throws InterruptedException {
		
		Thread.sleep(2000);
		 emailTxt.clear();
		emailTxt.sendKeys(email);
		
		  Thread.sleep(1000);
	      passwordTxt.clear();
		passwordTxt.sendKeys(password);
		
		Thread.sleep(1000);
		signinBtn.click();
	}
	public void waitForDashboard() throws InterruptedException {
        Thread.sleep(2000);
	}
	
	public void userCanSignout() {
		signoutBtn.click();
	}
}