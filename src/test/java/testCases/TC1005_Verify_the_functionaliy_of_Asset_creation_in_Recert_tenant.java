package testCases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AddNewAssetsPage;
import pageObjects.AssetsPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC1005_Verify_the_functionaliy_of_Asset_creation_in_Recert_tenant extends BaseClass{

	
	@Test(groups= {"LoginVerify"})
	public void verify_functionaliy_of_Asset_creation_in_Recert_tenant() throws IOException
	{
		HomePage home = new HomePage(driver);
		home.remove_Tenant();

		logger.info("Select Tenant");
		home.set_Tenant(p.getProperty("Tenant1"));
		
		home.click_Assets();
		
		AssetsPage assets = new AssetsPage(driver);
		assets.click_AddAssetsButton();
		
		AddNewAssetsPage newassets = new AddNewAssetsPage(driver);
		newassets.set_Customer(excel.getCellData("Assets", 1, 0));
		newassets.set_Location(excel.getCellData("Assets", 1, 1));// method to create location is not created
		newassets.set_Container(excel.getCellData("Assets", 1, 2));
		newassets.set_InServiceDate(excel.getCellData("Assets", 1, 4));
		newassets.set_SerialNumber(excel.getCellData("Assets", 1, 5));
		newassets.set_AltSerialNumber(excel.getCellData("Assets", 1, 6));
		newassets.click_Next();
		newassets.Selet_Part();
		newassets.click_Next();
		newassets.click_Submit();
		Assert.assertEquals(newassets.getSuccessMessage(), "Asset added successfully");
	}
}
