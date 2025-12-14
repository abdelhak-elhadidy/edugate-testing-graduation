package pages;
 
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AssignmentPage extends PageBase{

	public AssignmentPage(WebDriver driver) {
		super(driver);
	}
		 @FindBy(xpath = "//button[normalize-space()='Create Assignment']")
		 WebElement createAssignmentBtn ;

		  

		 public CreateAssignmentPage openCreateAssignmentSection()throws InterruptedException {
		        Thread.sleep(2000);
		        createAssignmentBtn.click();
		        return new CreateAssignmentPage(driver);
		    }
		
		
		
		
	}
