package testCases;

import java.io.IOException;

import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.UsersPage;
import testBase.BaseClass;

public class TC1004_Verify_the_functionality_of_creation_of_new_User_in_Recert_tenant extends BaseClass{

	
	@Test(groups= {"LoginVerify"})
	public void verify_UserCreation()
	{

		logger.info("Remove Existing Tenant");
		HomePage home = new HomePage(driver);
		home.remove_Tenant();

		logger.info("Select Tenant");
		home.set_Tenant(p.getProperty("Tenant1"));

		home.click_Users();
		
		UsersPage user = new UsersPage(driver);
		user.click_NewUser();
		try {
			user.set_FirstName(excel.getCellData("Users", 1, 0));
			user.set_LastName(excel.getCellData("Users", 1, 1));
			user.set_txtEmail(excel.getCellData("Users", 1, 2));
			user.set_Phone(excel.getCellData("Users", 1, 3));
			user.SelectRole();
			user.SelectFacility();// Method to select facility is not implemented
			user.click_Submit();
		} catch (IOException e) {
			logger.info("Error occured :"+ e.getMessage());
			e.printStackTrace();
		}
		
	}
}
