package testCases;

import org.testng.annotations.Test;

import pageObjects.AddNewCWPPage;
import pageObjects.PartCategoriesPage;
import testBase.BaseClass;

public class LM_TC010_VerifyCWPFeature extends BaseClass{
	
	@Test(groups = {"LoginVerify"})
	public void verify_Create_Update_Delete_CWP()
	{
		navigateToPartCategories();
		
		PartCategoriesPage partCategories = new PartCategoriesPage(driver);
		logger.info("Expand CWPTab");
		partCategories.expand_CWP();
		logger.info("Click Add New CWP Button");
		partCategories.click_AddNewCWP();
		
		logger.info("Enter CWP Name");
		AddNewCWPPage cwp = new AddNewCWPPage(driver);
		cwp.set_CWPName("123456");
		logger.info("Click Cancel");
		cwp.click_CancelCWP();
		logger.info("Click Add New CWP Button");
		partCategories.click_AddNewCWP();
		logger.info("Enter CWP Name");
		cwp.set_CWPName("123456");
		logger.info("Click Add button");
		cwp.click_AddCWP();
		logger.info("Enter value in Search ");
		cwp.set_SearchCWP("123456");
		logger.info("Edit CWP");
		cwp.click_EditCWP();
		logger.info("Update value");
		cwp.set_CWPName("123456");
		logger.info("Click on Submit");
		cwp.click_SubmitCWP();
		logger.info("Enter value in Search ");
		cwp.set_SearchCWP("123456");
		logger.info("click on delete cwp");
		cwp.click_DeleteCWP();
		logger.info("Collapse CWPTab");
		partCategories.expand_CWP();
		logger.info("***LM_TC010 Verified successfully***");
		logger.info("");
		
	}

}
