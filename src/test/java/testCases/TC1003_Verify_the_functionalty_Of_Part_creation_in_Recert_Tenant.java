package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AddNewPartsPage;
import pageObjects.HomePage;
import pageObjects.PartsConfirmSelectionPage;
import pageObjects.PartsDetailsPage;
import pageObjects.PartsEndConfigurationsPage;
import pageObjects.PartsPage;
import pageObjects.PartsWallReadingsPage;
import testBase.BaseClass;

public class TC1003_Verify_the_functionalty_Of_Part_creation_in_Recert_Tenant extends BaseClass{

	
	@Test(groups= {"LoginVerify"})
	public void verify_TC1003_Verify_the_functionalty_Of_Part_creation_in_Recert_Tenant() {

		logger.info("Remove Existing Tenant");
		HomePage home = new HomePage(driver);
		home.remove_Tenant();

		logger.info("Select Tenant");
		home.set_Tenant(p.getProperty("Tenant1"));

		home.click_Parts();

		PartsPage parts = new PartsPage(driver);
		parts.click_NewParts();

		try {
			AddNewPartsPage newParts = new AddNewPartsPage(driver);
			newParts.set_PartNumber(excel.getCellData("Parts", 1, 0));
			newParts.set_ExtPartNumber(excel.getCellData("Parts", 1, 1));
			newParts.set_NominalSize(excel.getCellData("Parts", 1, 2));
			newParts.set_Family(excel.getCellData("Parts", 1, 3));
			newParts.set_Style(excel.getCellData("Parts", 1, 4));
			newParts.set_Manufacturer(excel.getCellData("Parts", 1, 5));
			newParts.set_Degree(excel.getCellData("Parts", 1, 6));
			newParts.set_Length(excel.getCellData("Parts", 1, 7));
			newParts.set_Service(excel.getCellData("Parts", 1, 8));
			newParts.set_CWP(excel.getCellData("Parts", 1, 9));
			newParts.set_OD(excel.getCellData("Parts", 1, 10));
			newParts.set_ID(excel.getCellData("Parts", 1, 11));
			newParts.click_Next();
			PartsEndConfigurationsPage ecp = new PartsEndConfigurationsPage(driver);
			ecp.click_Next();
			
			PartsWallReadingsPage wr = new PartsWallReadingsPage(driver);
			wr.click_Next();
			
			PartsConfirmSelectionPage cs = new PartsConfirmSelectionPage(driver);
			cs.click_Submit();
			
			PartsDetailsPage pd = new PartsDetailsPage(driver);
			Assert.assertEquals(pd.get_PartsDetailsTitle(), true);
			
		} catch (Exception e) {
	
			Assert.fail();
			logger.info(e.getMessage());
		}
		
		
	}

}
