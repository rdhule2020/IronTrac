package testCases;

import org.testng.annotations.Test;

import pageObjects.AddServicePage;
import pageObjects.PartCategoriesPage;
import testBase.BaseClass;

public class LM_TC009_VerifyServiceFeature extends BaseClass{

	
	@Test(groups= {"LoginVerify"})
	public void verify_Create_Update_Delete_Service()
	{
		navigateToPartCategories();

		PartCategoriesPage partCategories = new PartCategoriesPage(driver);
		logger.info("Expand ServiceTab");
		partCategories.expand_Service();
		logger.info("Click Add new Service button");
		partCategories.click_AddNewService();
		
		AddServicePage service= new AddServicePage(driver);
		service.set_ServiceName("Service-RD-1012-1");
		service.click_CancelService();
		partCategories.click_AddNewService();
		service.set_ServiceName("Service-RD-1012-1");
		service.click_AddService();
		
	
		service.set_SearchService("Service-RD-1012-1");
		service.click_EditService();
		service.set_ServiceName("Service-RD-1012-2");
		service.click_SubmitService();
		
		partCategories.click_AddNewService();
		service.set_ServiceName("Service-RD-1012-3");
		service.click_AddService();
		service.set_SearchService("Service-RD-1012-3");
		service.click_DeleteService();
		
		partCategories.expand_Service();
		
		logger.info("LM_TC009 Verified successfully");
		
		
	}
}
