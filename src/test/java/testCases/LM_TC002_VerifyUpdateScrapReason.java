package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.ListManagerPage;
import pageObjects.LoginPage;
import testBase.BaseClass;

public class LM_TC002_VerifyUpdateScrapReason extends BaseClass {
	public HomePage home;
	public LoginPage login;
	public ListManagerPage listManager;

	@Test(groups= {("LoginVerify")})
	public void Verify_UpdateScrapReason()
	{
	
			logger.info("Remove Existing Tenant");
			HomePage home = new HomePage(driver);
			home.remove_Tenant();
			logger.info("Select Recert Tenant / Send Tenant Name as Recert");
			home.set_Tenant(p.getProperty("Tenant1"));

			logger.info("Click Settings");
			home.click_Settings();
			logger.info("Click ListManager");
			home.click_ListManager();

			listManager = new ListManagerPage(driver);
			logger.info("Verify search functionality by adding scrap reason in search field");
			try
			{
			listManager.Enter_reasonInSearch(excel.getCellData("ListManager", 1, 0));
			logger.info("Click Edit Scrap Reason");
			listManager.Edit_scrapReason();
			logger.info("Make some changes ");
			listManager.set_updatedScrapReason(excel.getCellData("ListManager", 1, 1));
			logger.info("Click on update ");
			listManager.Click_Update();
			String msg_UpdatedSucces = listManager.get_ScrapAdditionSuccessMessage();
			Assert.assertEquals(msg_UpdatedSucces, "Data saved successfully",
					"Error Occured while adding new Scrap reason");
			}catch(Exception e)
			{
				Assert.fail();
				logger.info("Test case failed :" +e.getMessage());
			}
			logger.info("***Test Case LM_TC002_VerifyUpdateScrapReason Executed Successfully***");

		
	}
}
