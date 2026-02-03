package testCases;

import org.testng.annotations.Test;

import pageObjects.AddNewNominalSizePage;
import pageObjects.HomePage;
import pageObjects.ListManagerPage;
import pageObjects.LoginPage;
import pageObjects.PartCategoriesPage;
import testBase.BaseClass;

public class LM_TC003_VerifyNominalSizeFunctionality extends BaseClass {

	public HomePage home;
	public LoginPage login;
	public ListManagerPage listManager;

	@Test(priority = 2, groups = { "LoginVerify" })
	public void create_NominalSize() {
		

			
			navigateToPartCategories();
			
			logger.info("Expand Nominal Size");

			PartCategoriesPage partCategoriesc = new PartCategoriesPage(driver);
			partCategoriesc.Expand_NominalSize();
			logger.info("Click Add new button");
			partCategoriesc.Click_AddNewNS();

			AddNewNominalSizePage nspage = new AddNewNominalSizePage(driver);
			logger.info("Enter Name");
			nspage.set_NameNS("NS-RD-1012-1");
			logger.info("Click Cancel");
			nspage.Click_CancelNS();
			logger.info("Click Ad neww Button");
			partCategoriesc.Click_AddNewNS();
			logger.info("Enter Name");
			nspage.set_NameNS("NS-RD-1012-1");
			logger.info("Click Add Button");
			nspage.Click_ADDNS();
			logger.info("Collapse Nominal size");
			partCategoriesc.Expand_NominalSize();
			logger.info("Nominal Size created ");

		

	}

//	//@Test
//	public void update_nominalSize()
//	{
//		// Modify Test Case in future
//
//		logger.info("Enter test in search field");
//		AddNewNominalSizePage nspage = new AddNewNominalSizePage(driver);
//		nspage.searchNS("NS-RD0912-1");
//		logger.info("");
//		logger.info("");
//		logger.info("");
//	}
//
//	
//	//@Test
//	public void delete_NominalSize()
//	{
//		// Modify Test Case in future
//	}
}
