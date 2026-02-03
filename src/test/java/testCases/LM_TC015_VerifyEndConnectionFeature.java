package testCases;

import org.testng.annotations.Test;

import pageObjects.AddEndConnectionPage;
import pageObjects.PartCategoriesPage;
import testBase.BaseClass;

public class LM_TC015_VerifyEndConnectionFeature extends BaseClass{

	@Test(groups= {"LoginVerify"})
	public void verify_Create_Update_Delete_EndConnectionPage()
	{
		navigateToPartCategories();
		
		PartCategoriesPage partCategories = new PartCategoriesPage(driver);
		logger.info("Expand EndConnection Tab");
		partCategories.expand_EndConnection();
		logger.info("Click Add New EndConnection Button");
		partCategories.click_AddNewEndConnection();
		
		logger.info("Enter EndConnection Name");
		AddEndConnectionPage endconnect = new AddEndConnectionPage(driver);
		endconnect.set_EndConnectionName("EndConnection-RD1210-1");
		logger.info("Click Cancel");
		endconnect.click_CancelEndConnection();
		logger.info("Click Add New EndConnection Button");
		partCategories.click_AddNewEndConnection();
		logger.info("Enter EndConnection Name");
		endconnect.set_EndConnectionName("EndConnection-RD1210-1");
		logger.info("Click Add button");
		endconnect.click_AddEndConnection();
		logger.info("EnterEndConnection value in Search ");
		endconnect.set_SearchEndConnection("EndConnection-RD1210-1");
		logger.info("Edit EndConnection");
		endconnect.click_EditEndConnection();
		logger.info("Update value");
		endconnect.set_EndConnectionName("EndConnection-RD1210-1");
		logger.info("Click on Submit");
		endconnect.click_SubmitEndConnection();
		logger.info("Enter value in Search ");
		endconnect.set_SearchEndConnection("EndConnection-RD1210-1");
		logger.info("click on delete EndConnection");
		endconnect.click_DeleteEndConnection();
		logger.info("Collapse EndConnection Tab");
		partCategories.expand_EndConnection();
		logger.info("***LM_TC015 Verified successfully***");
	}

}
