package testCases;

import org.testng.annotations.Test;

import pageObjects.AddNewEndConnectionSizePage;
import pageObjects.PartCategoriesPage;
import testBase.BaseClass;

public class LM_TC013_VerifyEndConnectionSize extends BaseClass{

	
	@Test(groups= {("LoginVerify")})
	public void verify_Create_Update_Delete_ECSize()
	{
		navigateToPartCategories();
		
		PartCategoriesPage partCategories = new PartCategoriesPage(driver);
		logger.info("Expand ECSizeTab");
		partCategories.expand_EndConnectionSize();;
		logger.info("Click Add New ECSize Button");
		partCategories.click_AddNewEndConnectionSize();;
		
		logger.info("Enter ECSize Name");
		AddNewEndConnectionSizePage ECSize = new AddNewEndConnectionSizePage(driver);
		ECSize.set_ECSizeName("ECSize-RD1210-1");
		logger.info("Click Cancel");
		ECSize.click_CancelECSize();
		logger.info("Click Add New ECSize Button");
		partCategories.click_AddNewEndConnectionSize();
		logger.info("Enter ECSize Name");
		ECSize.set_ECSizeName("ECSize-RD1210-1");
		logger.info("Click Add button");
		ECSize.click_AddECSize();
		logger.info("Enter value in Search ");
		ECSize.set_SearchECSize("ECSize-RD1210-1");
		logger.info("Edit ECSize");
		ECSize.click_EditECSize();
		logger.info("Update value");
		ECSize.set_ECSizeName("ECSize-RD1210-1");
		logger.info("Click on Submit");
		ECSize.click_SubmitECSize();
		logger.info("Enter value in Search ");
		ECSize.set_SearchECSize("ECSize-RD1210-1");
		logger.info("click on delete ECSize");
		ECSize.click_DeleteECSize();
		logger.info("Collapse ECSizeTab");
		partCategories.expand_EndConnectionSize();
		logger.info("***LM_TC013 Verified successfully***");
	
	}
}
