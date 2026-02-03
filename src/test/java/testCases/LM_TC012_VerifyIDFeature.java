package testCases;

import org.testng.annotations.Test;

import pageObjects.AddNewIDPage;
import pageObjects.PartCategoriesPage;
import testBase.BaseClass;

public class LM_TC012_VerifyIDFeature extends BaseClass{

	
	@Test(groups= {"LoginVerify"})
	public void verify_Create_Update_Delete_ID()
	{
		navigateToPartCategories();
		
		PartCategoriesPage partCategories = new PartCategoriesPage(driver);
		logger.info("Expand IDTab");
		partCategories.expand_ID();
		logger.info("Click Add New ID Button");
		partCategories.click_AddNewID();
		
		logger.info("Enter ID Name");
		AddNewIDPage Id = new AddNewIDPage(driver);
		Id.set_IDName("ID-RD-1210-1");
		logger.info("Click Cancel");
		Id.click_CancelID();
		logger.info("Click Add New ID Button");
		partCategories.click_AddNewID();
		logger.info("Enter ID Name");
		Id.set_IDName("ID-RD-1210-1");
		logger.info("Click Add button");
		Id.click_AddID();
		logger.info("Enter value in Search ");
		Id.set_SearchID("ID-RD-1210-1");
		logger.info("Edit ID");
		Id.click_EditID();
		logger.info("Update value");
		Id.set_IDName("ID-RD-1210-1");
		logger.info("Click on Submit");
		Id.click_SubmitID();
		logger.info("Enter value in Search ");
		Id.set_SearchID("ID-RD-1210-1");
		logger.info("click on delete ID");
		Id.click_DeleteID();
		logger.info("Collapse IDTab");
		partCategories.expand_ID();
		logger.info("***LM_TC012 Verified successfully***");
		logger.info("");
	}
}
