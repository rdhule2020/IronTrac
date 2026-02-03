package testCases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.ListPage;
import pageObjects.NewListPage;
import testBase.BaseClass;

public class TC1006_Verify_the_functionality_of_Inventory_list_creation_in_Recert_tenant extends BaseClass{
	
	@Test(groups= {"LoginVerify"})
	public void Verify_TC1006_verify_Inventory_list_creation_in_Recert_tenant() throws IOException
	{
		HomePage home = new HomePage(driver);
		home.remove_Tenant();

		logger.info("Select Tenant");
		home.set_Tenant(p.getProperty("Tenant1"));
		
		home.click_List();
		
		ListPage list = new ListPage(driver);
		list.click_NewListButton();
		
		NewListPage newlist = new NewListPage(driver);
		newlist.set_ListName(excel.getCellData("NewList", 1, 0));
		
		newlist.set_Customer(excel.getCellData("NewList", 1, 1));
		
		newlist.set_Location(excel.getCellData("NewList", 1, 2));
		
		newlist.set_Facility(excel.getCellData("NewList", 1, 3));
		
		newlist.click_Cancel();
		
		newlist.set_ListName(excel.getCellData("NewList", 1, 0));
		
		newlist.set_Customer(excel.getCellData("NewList", 1, 1));
		
		newlist.set_Location(excel.getCellData("NewList", 1, 2));
		
		newlist.set_Facility(excel.getCellData("NewList", 1, 3));
		
		newlist.click_Submit();
		
		Assert.assertEquals(newlist.getSuccessMessage(),"List added successfully");
		
		
		
	}

}
