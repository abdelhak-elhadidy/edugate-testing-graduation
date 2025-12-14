package tests;
 
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.TeacherDashboardPage;
import pages.AssignmentPage;
import pages.CreateAssignmentPage;
import pages.LoginPage;

public class CreateAssignmentHappyScenario extends TestBase{

	@Test
	
 	public void createAssignmentHappyScenario() throws InterruptedException {

		   LoginPage login = new LoginPage(driver);
		    driver.get("https://edugate-liard.vercel.app/login");
		    login.userCanLogin("john@galaxy.edu","asdf1234");
		    login.waitForDashboard();
		    
	   TeacherDashboardPage dashboardPage = new TeacherDashboardPage(driver);
	  
	    dashboardPage.handleAlertIfPresent();
	  
	    dashboardPage.clickAssignmentButton();

	    AssignmentPage assignmentPage = new AssignmentPage(driver);
	    assignmentPage.openCreateAssignmentSection();

	    CreateAssignmentPage createPage = new CreateAssignmentPage(driver);
	    String title ="Physics Quiz";
	    createPage.enterData(title, "12/25/2025", "https://docs.google.com/document/d/1FLAe5Z1Spjzxa5xm8rZEnm5D1b9V6-Nw/edit");
	   
	    createPage.selectClass();
	    Thread.sleep(3000);
	    createPage.selectSubject("Physics");
	    Thread.sleep(3000);
	    createPage.clickCreateAssignmentBtn();
	    Thread.sleep(3000);
	    Assert.assertTrue(driver.getPageSource().contains(title));
	    
	    Thread.sleep(3000);
}
}