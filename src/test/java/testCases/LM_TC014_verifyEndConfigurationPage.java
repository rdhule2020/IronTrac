package testCases;

import org.testng.annotations.Test;

import pageObjects.AddEndConfigurationPage;
import pageObjects.PartCategoriesPage;
import testBase.BaseClass;

public class LM_TC014_verifyEndConfigurationPage extends BaseClass{
		
	@Test(groups= {"LoginVerify"})
	public void verify_Create_Update_Delete_EndConfigurationPage()
	{
		navigateToPartCategories();
		
		PartCategoriesPage partCategories = new PartCategoriesPage(driver);
		logger.info("Expand EndConfigurationTab");
		partCategories.expand_EndConfiguration();
		logger.info("Click Add New EndConfiguration Button");
		partCategories.click_AddNewEndConfiguration();
		
		logger.info("Enter EndConfiguration Name");
		AddEndConfigurationPage EConfig = new AddEndConfigurationPage(driver);
		EConfig.set_EndConfigurationName("EndConfiguration-RD1210-1");
		logger.info("Click Cancel");
		EConfig.click_CancelEndConfiguration();
		logger.info("Click Add New EndConfiguration Button");
		partCategories.click_AddNewEndConfiguration();
		logger.info("Enter EndConfiguration Name");
		EConfig.set_EndConfigurationName("EndConfiguration-RD1210-1");
		logger.info("Click Add button");
		EConfig.click_AddEndConfiguration();
		logger.info("Enter value in Search ");
		EConfig.set_SearchEndConfiguration("EndConfiguration-RD1210-1");
		logger.info("Edit EndConfiguration");
		EConfig.click_EditEndConfiguration();
		logger.info("Update value");
		EConfig.set_EndConfigurationName("EndConfiguration-RD1210-1");
		logger.info("Click on Submit");
		EConfig.click_SubmitEndConfiguration();
		logger.info("Enter value in Search ");
		EConfig.set_SearchEndConfiguration("EndConfiguration-RD1210-1");
		logger.info("click on delete EndConfiguration");
		EConfig.click_DeleteEndConfiguration();
		logger.info("Collapse EndConfiguration Tab");
		partCategories.expand_EndConfiguration();
		logger.info("***LM_TC014 Verified successfully***");
	}
}
