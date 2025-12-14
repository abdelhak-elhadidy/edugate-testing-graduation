package pages;
 
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;


public class CreateAssignmentPage extends PageBase{
	
    public CreateAssignmentPage(WebDriver driver) {
		super(driver);
	}

    @FindBy(xpath ="//input[@id='title']")
    WebElement assignmentTitleInput;

    @FindBy(id = "dueDate")
    WebElement dueDateInput;
    
    @FindBy(id = "link") 
    WebElement linkInput;
        
    @FindBy(xpath = "//button[span[text()='Select Subject']]")
    WebElement subjectDropdownButton;
    
    @FindBy(xpath = "//button/span[text()='Select Class']/parent::button")
    WebElement classDropdown;
    
    @FindBy(css="button[type='submit']")
	WebElement createAssignmentBtn;
    
    
    public void enterData(String title,String dueDate,String link) throws InterruptedException{
    	Thread.sleep(2000);
    	  assignmentTitleInput.sendKeys(title);
    	  
    		Thread.sleep(2000);
    	  dueDateInput.sendKeys(dueDate);
    	  
    		Thread.sleep(2000);
    	  linkInput.sendKeys(link);
    }
    
    
    public void selectSubject(String subjectName) throws InterruptedException {
    	
		WebElement dropDown = driver.findElement(By.xpath("/html/body/div[2]/main/div/div/div/div[2]/div[2]/form/div/div[2]/div[2]/select"));
		Select makeDropDown = new Select(dropDown);
		makeDropDown.selectByValue("Physics");

		
    }
    public void selectClass()throws InterruptedException {
    
    	WebElement dropDown = driver.findElement(By.xpath("/html/body/div[2]/main/div/div/div/div[2]/div[2]/form/div/div[2]/div[1]/select"));
		Select makeDropDown = new Select(dropDown);
		makeDropDown.selectByValue("Class 10B");
    }
   
    public void clickCreateAssignmentBtn()throws InterruptedException {
    	Thread.sleep(2000);
    	createAssignmentBtn.click();
    }

}
