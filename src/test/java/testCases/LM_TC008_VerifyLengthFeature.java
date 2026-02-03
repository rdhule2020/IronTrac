package testCases;

import org.testng.annotations.Test;

import pageObjects.AddNewLengthPage;
import pageObjects.PartCategoriesPage;
import testBase.BaseClass;

public class LM_TC008_VerifyLengthFeature extends BaseClass{

	
	@Test(groups= {"LoginVerify"})
	public void verify_Create_Update_Delete_Length()
	{
		navigateToPartCategories();

		PartCategoriesPage partCategories = new PartCategoriesPage(driver);
		logger.info("Expand Length Tab");
		partCategories.expand_Length();
		logger.info("Click Add new Length button");
		partCategories.click_AddNewLength();
		
		AddNewLengthPage length= new AddNewLengthPage(driver);
		length.set_LengthName("Length-RD-1012-50");
		length.click_CancelLength();
		partCategories.click_AddNewLength();
		length.set_LengthName("Length-RD-1012-50");
		length.click_AddLength();
		
		//Assert.assertEquals(length.get_SuccessMessage(), "Data saved successfully");
		length.set_SearchLength("Length-RD-1012-50");
		length.click_EditLength();
		length.set_LengthName("Length-RD-1012-60");
		length.click_SubmitLength();
		
		//Assert.assertEquals(length.get_SuccessMessage(), "Data saved successfully");
		partCategories.click_AddNewLength();
		length.set_LengthName("Length-RD-1012-70");
		length.click_AddLength();
		length.set_SearchLength("Length-RD-1012-70");
		length.click_DeleteLength();
		//Assert.assertEquals(length.get_DeleteSuccessMessage(), "Data removed successfully");
		partCategories.expand_Length();
		
		logger.info("LM_TC008 Verified successfully");
		
		
	}
}
