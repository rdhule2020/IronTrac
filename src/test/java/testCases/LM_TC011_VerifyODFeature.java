package testCases;

import org.testng.annotations.Test;

import pageObjects.AddNewODPage;
import pageObjects.PartCategoriesPage;
import testBase.BaseClass;

public class LM_TC011_VerifyODFeature extends BaseClass{

	
	
	@Test(groups = {"LoginVerify"})
	public void verify_create_Update_Delete_ODfeature()
	{
		navigateToPartCategories();
		
		PartCategoriesPage partCategories = new PartCategoriesPage(driver);
		logger.info("Expand ODTab");
		partCategories.expand_OD();
		logger.info("Click Add New OD Button");
		partCategories.click_AddNewOD();
		
		logger.info("Enter OD Name");
		AddNewODPage od = new AddNewODPage(driver);
		od.set_ODName("OD-RD-1210-1");
		logger.info("Click Cancel");
		od.click_CancelOD();
		logger.info("Click Add New OD Button");
		partCategories.click_AddNewOD();
		logger.info("Enter OD Name");
		od.set_ODName("OD-RD-1210-1");
		logger.info("Click Add button");
		od.click_AddOD();
		logger.info("Enter value in Search ");
		od.set_SearchOD("OD-RD-1210-1");
		logger.info("Edit OD");
		od.click_EditOD();
		logger.info("Update value");
		od.set_ODName("OD-RD-1210-1");
		logger.info("Click on Submit");
		od.click_SubmitOD();
		logger.info("Enter value in Search ");
		od.set_SearchOD("OD-RD-1210-1");
		logger.info("click on delete OD");
		od.click_DeleteOD();
		logger.info("Collapse ODTab");
		partCategories.expand_OD();
		logger.info("***LM_TC011 Verified successfully***");
		logger.info("");
	}
	
}
