package testCases;

import org.testng.annotations.Test;

import pageObjects.AddNewFamilyPage;
import pageObjects.PartCategoriesPage;
import testBase.BaseClass;

public class LM_TC004_VerifyFamilyfeature extends BaseClass{


	
	@Test(groups= {("LoginVerify")})
	public void verify_CreateFamily() 
	{
		
			navigateToPartCategories();

			logger.info("Expand Family");

			PartCategoriesPage partCategories = new PartCategoriesPage(driver);
			partCategories.Expand_Family();

			logger.info("Click Add Family");
			partCategories.Click_AddNewFamily();
			AddNewFamilyPage family = new AddNewFamilyPage(driver);
			logger.info("Enter Name");
			family.set_FamilyName("Family-RD-1012-1");
			logger.info("Select Pressure Test Category");
			family.Select_PressureTestCategory("Multi Test");
			logger.info("Select Test Type");
			family.Select_TesttypeCategory("Flapper");
			logger.info("Enter Duration");
			family.set_Duration("10");
			logger.info("Enter Sequence");
			family.set_Sequence("1");
			logger.info("Select Yes");
			family.click_Yes();
			logger.info("Click Add New Test");
			family.click_AddNewTest();
			logger.info("Select Test Type");
			family.Select_TesttypeCategory("Differential");
			logger.info("Enter Duration");
			family.set_Duration("10");
			logger.info("Enter Sequence");
			family.set_Sequence("2");
			logger.info("Select No");
			family.click_No();
			logger.info("Click Submit");
			family.Click_SubmitFamily();
			logger.info("Family Added Successfully");
			partCategories.Expand_Family();

			logger.info("Add Family verified successfully ");
		

	}
	
	
	// Create below listed test cases in future
	// @Test
	public void verify_UpdateFamily() {

	}

	// @Test
	public void verify_DeleteFamily() {

	}

}
