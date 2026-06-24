package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import pageObjects.CustomerDetailsPage;
import pageObjects.CustomerPage;
import pageObjects.CustomerServiceLevelsPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.NewContainerPage;
import testBase.BaseClass;

public class TC1001_Verify_the_functionality_of_Customer_Creaton_in_Recert_Tenant extends BaseClass {

	public static CustomerDetailsPage customerDetails;
	public static HomePage home;
	public static LoginPage login;
	public static NewContainerPage ncp;

	@Test(priority = 1, groups = { ("LoginVerify") })
	public void Verify_the_functionality_of_Customer_Creaton_in_Recert_Tenant() {
		SoftAssert sa = new SoftAssert();
		login = new LoginPage(driver);

//		try
//		{


		logger.info("Remove Existing Tenant");
		home = new HomePage(driver);
		home.remove_Tenant();
		logger.info("Select Recert Tenant / Send Tenant Name as Recert");
		home.set_Tenant(p.getProperty("Tenant1"));

		logger.info("Select Customer from left menu");
		home.click_CustomersModule();

		// Write a script to add new customer
		CustomerPage cust = new CustomerPage(driver);
		logger.info("Click on  New Customer button");
		cust.click_NewCustomer();

		logger.info("Enter Mandatory Fields");
		cust.set_Name(customer.getProperty("Name"));
		cust.set_DisplayName(customer.getProperty("DisplayName"));
		cust.set_LocationName(customer.getProperty("LocationName"));
		logger.info("Click on Submit");
		cust.click_Submit();

		String successmsg = cust.get_successMessage();
		String errorMsg = cust.get_ErrorMessage();
//		logger.info("Verify Assert for success message");
//		sa.assertEquals(successmsg, "Customer added successfully", "success mesage not found");
//		logger.info("Verify Assert for error message");
//		sa.assertEquals(errorMsg, "A customer with this name already exists. Please use a different name." );

		if (successmsg != null && successmsg.trim().equalsIgnoreCase("Customer added successfully")) {

			staticWait(5);
			logger.info("Click on Name Filter icon");
			cust.click_NameFilter();
			logger.info("Enter same name");
			cust.set_filterValue(customer.getProperty("Name"));
			logger.info("Click on Filter button");
			cust.Click_filter();
			staticWait(5);
			logger.info("Click on the name");
			cust.select_required_customer();
			logger.info("Click on Container tab");
			CustomerDetailsPage customerDetails = new CustomerDetailsPage(driver);
			customerDetails.click_Tab_Containers();

			staticWait(5);
			NewContainerPage ncp = new NewContainerPage(driver);
			logger.info("Click on New Container button");
			ncp.click_New_Container();

		} else if (errorMsg != null && errorMsg.trim()
				.equalsIgnoreCase("A customer with this name already exists. Please use a different name.")) {

			logger.info("Click on cancel button");
			cust.click_Cancel();
			logger.info("Click on breadcrumb lable customer");
			cust.click_breadcrumb_Customer();

			staticWait(5);
			// Thread.sleep(5000);
			logger.info("Click on Name Filter icon");
			cust.click_NameFilter();
			staticWait(5);
			logger.info("Enter same name");
			cust.set_filterValue(customer.getProperty("Name"));
			logger.info("Click on Filter button");
			cust.Click_filter();
			logger.info("Click on the name");
			staticWait(10);
			cust.select_required_customer();
			logger.info("Click on Container tab");
			customerDetails = new CustomerDetailsPage(driver);
			customerDetails.click_Tab_Containers();
			staticWait(5);
			
			

		} else {
			Assert.fail("Neither success nor error message occured");
		}

		// ---------
		logger.info("Click on New Container button");
		NewContainerPage ncp = new NewContainerPage(driver);
		ncp.click_New_Container();
		staticWait(5);
		logger.info("Add Mandatory fields");
		ncp.set_ContainerName(customer.getProperty("ContainerName"));
		logger.info("Click Cancel");
		ncp.click_cancel();
		ncp.click_New_Container();
		logger.info("Add Mandatory fields");
//						staticWait(5);
		ncp.set_ContainerName(customer.getProperty("ContainerName"));
		logger.info("Click submit");
		ncp.click_submit();
		ncp.click_cancel();
//		String containerError = ncp.get_ErrorMsg();
//		if(containerError.equalsIgnoreCase("Name already exists")) {
//		ncp.click_cancel();
//		}
		// -----------
		customerDetails = new CustomerDetailsPage(driver);
		logger.info("Click on Service Level Tab");
		customerDetails.click_Tab_ServiceLevels();
		CustomerServiceLevelsPage csl = new CustomerServiceLevelsPage(driver);
		// Add remaining code

		logger.info("Click on New Service Level button");
		csl.click_NewServiceLevel();
		logger.info(
				"Click on \"Select Service\" dropdown and Enter \"Automation-Smoke-Service Lavel A\" and click on Enter");
		csl.Select_ServiceLevel();
		logger.info("Click on Submit");
		csl.click_submit_ServiceLevel();
//						logger.info("Click on New Service Level button");
//						csl.click_NewServiceLevel();
//						logger.info(
//								"Click on \"Select Service\" dropdown and Enter \"Automation-Smoke-Service Lavel A\" and click on Enter");
//						csl.Select_ServiceLevel();
//						logger.info("Click on Cancel");

//		sa.assertAll();
//		}catch(Exception e)
//		{
//			e.getMessage();
//		}

//		logger.info("");
//		logger.info("");
//		logger.info("");

	}




}
