package testCases;

import org.testng.annotations.Test;

import pageObjects.AddNewManufacturerPage;
import pageObjects.PartCategoriesPage;
import testBase.BaseClass;

public class LM_TC006_VerifyManufacturerFeature extends BaseClass {

	@Test(groups = { "LoginVerify" })
	public void verify_CreateManufacturer() {

		navigateToPartCategories();
		PartCategoriesPage partCategories = new PartCategoriesPage(driver);
		logger.info("Expand Manufacturer Tab");
		partCategories.expand_Manufacturer();
		logger.info("Click Add new Manufacturer button");
		partCategories.click_AddNewManufacturer();

		// Add New MF
		logger.info("Enter manufacturer name");
		AddNewManufacturerPage manufacturer = new AddNewManufacturerPage(driver);
		manufacturer.set_MFName("Manufacturer-RD-1012-1");
		logger.info("Click Cancel");
		manufacturer.click_CancelMF();
		logger.info("Click Add New button");
		partCategories.click_AddNewManufacturer();
		logger.info("Enter manufacturer Name");
		manufacturer.set_MFName("Manufacturer-RD-1012-1");
		logger.info("Click Add");
		manufacturer.click_AddMF();

		// Search
		logger.info("Search Manufacturer ");
		manufacturer.set_SearchMF("Manufacturer-RD-1012-1");
		logger.info("Edit Manufacturer");
		manufacturer.click_EditMF();
		logger.info("Click on Submit to update");
		manufacturer.click_SubmitMF();

		logger.info("Click Add New button");
		partCategories.click_AddNewManufacturer();
		logger.info("Enter manufacturer Name");
		manufacturer.set_MFName("Manufacturer-RD-1012-0");
		logger.info("Click Add");
		manufacturer.click_AddMF();
		logger.info("Search Manufacturer ");
		manufacturer.set_SearchMF("Manufacturer-RD-1012-0");
		logger.info("Click Delete");
		manufacturer.click_DeleteMF();
		logger.info("Collapse");
		partCategories.expand_Manufacturer();
		logger.info("Manufasturer verified successfully");

//		logger.info("");
	}

}
