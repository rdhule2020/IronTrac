package testCases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.ListManagerPage;
import pageObjects.LoginPage;
import testBase.BaseClass;

public class LM_TC001_VerifyScrapReasonFunctionality extends BaseClass{
	public HomePage home ;
	public LoginPage login;
	public ListManagerPage listManager;
	
	
	
	@Test(priority = 1, groups = { ("LoginVerify") })
	public void Verify_ScrapReasonFunctionality() throws IOException  {
		
		

			logger.info("Remove Existing Tenant");
			HomePage home = new HomePage(driver);
			home.remove_Tenant();
			logger.info("Select Recert Tenant / Send Tenant Name as Recert");
			home.set_Tenant(p.getProperty("Tenant1"));

			logger.info("Click Settings");
			home.click_Settings();
			logger.info("Click ListManager");
			home.click_ListManager();
			logger.info("Click On Part Categories");

			listManager = new ListManagerPage(driver);
			listManager.click_PartCategories();
			
			logger.info("Click on Scrap Reasons");
			listManager.click_ScrapReasons();

			logger.info("click on Add reason");
			listManager.Click_AddReason();

			logger.info("Send scrap reason in the textbox");
			//listManager.set_ScrapReason(LM.getProperty("ScrapReason"));
			listManager.set_ScrapReason(excel.getCellData("ListManager", 1, 0));
			logger.info("click Cancel");
			listManager.Click_Scrap_Cancel();

			logger.info("click on Add reason Again");
			listManager.Click_AddReason();

			logger.info("Send scrap reason in the textbox");
			//listManager.set_ScrapReason(LM.getProperty("ScrapReason"));
			listManager.set_ScrapReason(excel.getCellData("ListManager", 1, 0));
			logger.info("click submit");
			listManager.Click_Scrap_Submit();

			String msg_Succes = listManager.get_ScrapAdditionSuccessMessage();
			Assert.assertEquals(msg_Succes, "Data saved successfully", "Error Occured while adding new Scrap reason");
		
	}
	
	
	
	
	
	
	
	//@Test(priority =2)
//	public void Verify_ScrapReasonFunctionality()
	//{

		
		
		
//		
//		logger.info("");
//		logger.info("");
//		logger.info("");
//		logger.info("");
//		logger.info("");
//		logger.info("");
//		logger.info("");
//		logger.info("");
//		logger.info("");
		
// 	}
	

}
