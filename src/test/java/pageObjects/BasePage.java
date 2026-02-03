package pageObjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class BasePage {
	public static ExtentTest test;
	public WebDriver driver;
	public WebDriverWait wait;
	public SoftAssert softassert;

	public BasePage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);

	}

	public void Click_Element(WebElement element) {
		wait.until(ExpectedConditions.elementToBeClickable(element)).click();
	}

	public void Click_ElementByJS(WebElement element) {
		{
			wait.until(ExpectedConditions.elementToBeClickable(element));
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].click();", element);

		}

	}

	public void Click_ElementByJS(By locator) {
		{
			wait.until(ExpectedConditions.elementToBeClickable(locator));
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].click();", locator);

		}

	}

	// ---------------------------------------------

	// Method to send data
	public static void custom_sendkeysBy(WebElement element, String value, String fieldname) {
		try {
			if (element.isEnabled() == true) {
				element.sendKeys(value);
				test.log(Status.PASS, fieldname + " value successfully sent ==" + value);

			}
		} catch (Exception ex) {
			test.log(Status.FAIL, " unable to send value ==" + ex);
		}
	}

	// Click method
	public static void custom_click(WebElement btn, String fieldname) {
		try {

			if (btn.isDisplayed() && btn.isEnabled()) {
				btn.click();
				test.log(Status.PASS, "Button Clicked successfully" + fieldname);
			}
		} catch (Exception ex) {
			test.log(Status.FAIL, fieldname + " Unable to click button " + ex);
			System.out.println("Unable to click: " + ex);
		}
	}

	// Get text
	public static void getText(WebElement element) {
		try {
			if (element.isDisplayed() == true) {
				String text = element.getText();
				test.log(Status.PASS, "text ==" + text);
			}
		} catch (Exception ex) {
			test.log(Status.FAIL, "Element is not available");
		}
	}


//*************************************By Loctors ****************************************
	public void click(By by) {
		wait.until(ExpectedConditions.elementToBeClickable(by)).click();
	}

	public void click_ElementByJS(By by) {
		{
			wait.until(ExpectedConditions.elementToBeClickable(by));
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].click();", by);

		}
		
		
	}
	
	public void sendKeys(By by, String value)
	{
		wait.until(ExpectedConditions.visibilityOfElementLocated(by)).sendKeys(value);;
		
	}
	
	
//	-------------------------------
	public static void selectFromCustomDropdown(
	        WebDriver driver,
	        WebElement dropdown,
	        WebElement options,
	        String value) {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    // Open dropdown
	    wait.until(ExpectedConditions.elementToBeClickable(dropdown)).click();

	    // Wait for options to appear
	    List<WebElement> optionList =
	            (List<WebElement>) wait.until(ExpectedConditions.visibilityOf(options));

	    for (WebElement option : optionList) {
	        if (option.getText().trim().equalsIgnoreCase(value)) {
	            option.click();
	            return;
	        }
	    }

	    throw new RuntimeException("Option not found: " + value);
	}

}
