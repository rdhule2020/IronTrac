package testCases;

import org.testng.annotations.Test;

import pageObjects.AddNewStylePage;
import pageObjects.PartCategoriesPage;
import testBase.BaseClass;

public class LM_TC005_VerifyStyleFeature extends BaseClass {
	
	
	
	@Test(priority=1,groups= {("LoginVerify")})
	public void verify_CreateStyle()
	{
	
		
		navigateToPartCategories();
		
		PartCategoriesPage partCategories = new PartCategoriesPage(driver);
		logger.info("Expand Style");
		partCategories.Expand_Style();
		logger.info("Click on Add New");
		partCategories.click_AddNewStyle();
		
		logger.info("Enter Style name");
		AddNewStylePage style = new AddNewStylePage(driver);
		style.set_StyleName("Style-RD-1012-1");
		logger.info("Click Cancel");
		style.click_CancelStyle();
		logger.info("Click Add New button");
		partCategories.click_AddNewStyle();
		logger.info("Enter Style Name");
		style.set_StyleName("Style-RD-1012-1");
		logger.info("Click Add");
		style.click_Add();
		
		//Verify Edit
		logger.info("Enter value in search field");
		style.Enter_StyleInSearch("Style-RD-1012-1");
		logger.info("Click Edit Button");	
		style.Click_Edit();
		logger.info("Enter Style Name");
		style.set_StyleName("1");
		logger.info("Click Submit");
		style.click_Submit();
		//Verify Delete
		logger.info("Enter value in search field");
		style.Enter_StyleInSearch("Style-RD-1012-1");
		logger.info("Click Delete");
		
	
		partCategories.Expand_Style();
	
		logger.info("Collapse Style");
		partCategories.Expand_Style();
		
		
	}
	


}
