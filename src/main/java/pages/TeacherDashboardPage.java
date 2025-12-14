package pages;
 
import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class TeacherDashboardPage extends PageBase{

       

    public TeacherDashboardPage(WebDriver driver) {
    	super(driver);
    }


    @FindBy(xpath = "//a[.//span[normalize-space(text())='Assignments']]")
	WebElement assignmentsBtn;
	
	public void handleAlertIfPresent() throws InterruptedException{
	    try {
	        Alert alert = driver.switchTo().alert();
	        alert.accept();  
	          } 
	    catch (NoAlertPresentException e) {
	        System.out.println("No alert appeared.");
	    }
	}
	
    
    public void clickAssignmentButton() throws InterruptedException {
        Thread.sleep(2000);
        assignmentsBtn.click();
    }
}