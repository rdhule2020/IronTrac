package testCases;

import org.testng.annotations.Test;

import pageObjects.AddNewDegreePage;
import pageObjects.PartCategoriesPage;
import testBase.BaseClass;

public class LM_TC007_VerifyDegreeFeature extends BaseClass{

	
	
	@Test(groups= {"LoginVerify"})
	public void verify_Create_Edit_Update_Delete_Degree()
	{
	
		navigateToPartCategories();

		PartCategoriesPage partCategories = new PartCategoriesPage(driver);
		logger.info("Expand Degree Tab");
		partCategories.expand_Degree();
		logger.info("Click Add new Degree button");
		partCategories.click_AddNewDegree();
		
		//Add New Page
		AddNewDegreePage degree = new AddNewDegreePage(driver);
		degree.set_DegreeName("Degree-RD-1012-1");
		degree.click_CancelDegree();
		partCategories.click_AddNewDegree();
		degree.set_DegreeName("Degree-RD-1012-1");
		degree.click_AddDegree();
		
		degree.set_SearchDegree("Degree-RD-1012-1");
		degree.click_EditDegree();
		degree.set_DegreeName("Degree-RD-1012-2");
		degree.click_SubmitDegree();
		
		partCategories.click_AddNewDegree();
		degree.set_DegreeName("Degree-RD-1012-3");
		degree.click_AddDegree();
		degree.set_SearchDegree("Degree-RD-1012-3");
		degree.click_DeleteDegree();
		partCategories.expand_Degree();
		
		logger.info("Degree page verified successfully");
		
	}
}
