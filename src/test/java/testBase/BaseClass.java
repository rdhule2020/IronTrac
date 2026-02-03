package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

import org.apache.logging.log4j.LogManager;//log4j
import org.apache.logging.log4j.Logger;//log4j
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import pageObjects.HomePage;
import pageObjects.ListManagerPage;
import pageObjects.LoginPage;
import utilities.ExcelUtility;


public class BaseClass {

	
	protected static WebDriver driver;
	protected static ExcelUtility excel;
	protected static Properties p;
	protected static Properties customer;
	protected static Properties LM;
	public Logger logger; //log4j
	
	
	@BeforeSuite
	public void OpenConfiguration() throws IOException
	{
		excel = new ExcelUtility("./testData/IronTrac_TestData.xlsx");
		// Loading config.properties file
		FileReader file = new FileReader("./src//test/resources/config.properties");
		p = new Properties();
		p.load(file);

		// Customer.config
		FileReader custfile = new FileReader("./src//test/resources/customer.properties");
		customer = new Properties();
		customer.load(custfile);
		
		//ListManager
		FileReader LMfile = new FileReader("./src//test/resources/LM_config.properties");
		LM = new Properties();
		LM.load(LMfile);
	}
	
	
	
	@BeforeClass
	@Parameters({"os", "Browser"})
	public void setup(String os, String br) throws IOException
	{
		
		//log manager
		this.logger = LogManager.getLogger(this.getClass());
	
		logger.info("Launch browser");
		
		switch(br.toLowerCase())
		{
		case "chrome" :	driver = new ChromeDriver(); break;
		case "edge" : driver = new EdgeDriver(); break;
		case "firefox" : driver = new FirefoxDriver(); break;
		default : System.out.println("Invalid browser name...."); return;
		}
		
	
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	
		logger.info("Navigate to url for IronTrac");
		driver.get(p.getProperty("appUrl"));  // Reading URL from properties file
		driver.manage().window().maximize();
	}
	
	@AfterClass
	public void tearDown()
	{
		driver.quit();
	}
	
	
	//@AfterSuite
	public void CloseConfiguration() {
		
		if (p != null) {
	        p.clear();  // Clear all properties
	        p = null;   // Set the Properties object to null (optional)
	    }
		
	    if (customer != null) {
	    	customer.clear();  // Clear all properties
	    	customer = null;   // Set the Properties object to null (optional)
	    }
	    

		if (LM != null) {
			LM.clear();  // Clear all properties
			LM = null;   // Set the Properties object to null (optional)
	    }
	    
	    System.out.println("Test suite execution completed. Configuration closed.");
	}
	
	//static wait for pause
	public void staticWait(int seconds)
	{
		LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(seconds));
	}
	
	@BeforeMethod(alwaysRun = true, onlyForGroups = { "LoginVerify" })
	public void Login() {
		LoginPage login = new LoginPage(driver);
		login = new LoginPage(driver);
		logger.info("Enter Username");
		login.setUsername(p.getProperty("Username"));
		logger.info("Click Submit");
		login.click_Submit();
		logger.info("Enter Password");
		login.setPassword(p.getProperty("Password"));
		logger.info("Click Continue");
		login.click_Continue();
		

	}

	@AfterMethod(alwaysRun = true, onlyForGroups = { "LoginVerify" })
	public void LogOut() {
		HomePage home = new HomePage(driver);
		home.click_AppTester();
		logger.info("Click on Signout");
		home.click_SignOut();
		LoginPage login = new LoginPage(driver);
		logger.info("Verify user landed on login page or not");
		if (login.get_LoginMessage().equalsIgnoreCase("Log in to IronTrac to continue to IronTrac.")) {
			logger.info("User Signed Out successfully");
		}
	}
	
	public void navigateToPartCategories() {

	    logger.info("Remove Existing Tenant");
	    HomePage home = new HomePage(driver);
	    home.remove_Tenant();

	    logger.info("Select Tenant");
	    home.set_Tenant(p.getProperty("Tenant1"));

	    logger.info("Click Settings");
	    home.click_Settings();

	    logger.info("Click ListManager");
	    home.click_ListManager();

	    logger.info("Click Part Categories");
	    ListManagerPage listManager = new ListManagerPage(driver);
	    listManager.click_PartCategories();
	}

	
	
	//Method to Capture screenshots
	public static String captureScreen(String tname) throws IOException {

		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
				
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\" + tname + "_" + timeStamp + ".png";
		File targetFile=new File(targetFilePath);
		
		sourceFile.renameTo(targetFile);
			
		return targetFilePath;

	}
}
