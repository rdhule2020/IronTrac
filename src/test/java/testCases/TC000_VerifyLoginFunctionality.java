package testCases;

import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import testBase.BaseClass;

public class TC000_VerifyLoginFunctionality extends BaseClass {

	@Test(priority = 1)
	public void LoginWith_Invalid_Username_And_Password() {
		logger.info("Start TC001 Execution");

		LoginPage login = new LoginPage(driver);

		logger.info("Enter Username");
		login.setUsername(p.getProperty("Username"));
		logger.info("Click Submit");
		login.click_Submit();
		logger.info("Enter Password");
		login.setPassword(p.getProperty("WrongPasswrod"));
		logger.info("Click Continue");
		login.click_Continue();
		logger.info("Verify Wrong credentials Message");
		if (login.get_ErrorMessage().equalsIgnoreCase("Wrong email or password")) {
			logger.info("Click on Edit Button");
			login.click_Edit();
			logger.info("Clear username");
			login.clear_Username();

		}

	}

	@Test(priority = 5)
	public void LoginWithValidcredentials() {

		logger.info("Start TC001 Execution");

		LoginPage login = new LoginPage(driver);

		logger.info("Enter Username");
		login.setUsername(p.getProperty("Username"));
		logger.info("Click Submit");
		login.click_Submit();
		logger.info("Enter Password");
		login.setPassword(p.getProperty("Password"));
		logger.info("Click Continue");
		login.click_Continue();
		logger.info("Click on UserProfile -AppTester");

		HomePage home = new HomePage(driver);
		home.click_AppTester();
		logger.info("Click on Signout");
		home.click_SignOut();
		logger.info("Verify user landed on login page or not");
		if (login.get_LoginMessage().equalsIgnoreCase("Log in to IronTrac to continue to IronTrac.")) {
			logger.info("User Signed Out successfully");
		}

	}

	/*
	 * Automate negative scenarios later
	 * 
	 * 
	 * @Test(priority=2) public void
	 * LoginWith_Invalid_Username_And_Correct_Password() {
	 * logger.info("Start TC001 Execution");
	 * 
	 * LoginPage login = new LoginPage(driver);
	 * 
	 * logger.info("Enter Username"); login.setUsername(p.getProperty("Username"));
	 * logger.info("Click Submit"); login.click_Submit();
	 * logger.info("Enter Password"); login.setPassword(p.getProperty("Password"));
	 * logger.info("Click Continue"); login.click_Continue();
	 * 
	 * 
	 * logger.info(""); logger.info(""); logger.info("");
	 * 
	 * 
	 * }
	 * 
	 * //@Test(priority=3) public void
	 * LoginWith_valid_Username_And_Invalid_Password() {
	 * logger.info("Start TC001 Execution");
	 * 
	 * LoginPage login = new LoginPage(driver);
	 * 
	 * logger.info("Enter Username"); login.setUsername(p.getProperty("Username"));
	 * logger.info("Click Submit"); login.click_Submit();
	 * logger.info("Enter Password"); login.setPassword(p.getProperty("Password"));
	 * logger.info("Click Continue"); login.click_Continue();
	 * 
	 * 
	 * logger.info(""); logger.info(""); logger.info("");
	 * 
	 * }
	 */
}
