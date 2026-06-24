package pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddNewFamilyPage extends BasePage{

	public AddNewFamilyPage(WebDriver driver) {
		super(driver);
		
	}
	
	//Add New Family Page
	
		@FindBy(xpath = "//input[@placeholder='Enter Family Code']")
		WebElement txt_FamilyCode;
		@FindBy(xpath="//input[@placeholder='Select Category']")WebElement txt_PartCategories;
		@FindBy(xpath = "//div[@class='k-list-content']//ul//li")
		List<WebElement> list_PartCategory;
		
		@FindBy(xpath = "//input[@placeholder='Enter Test Type']")
		WebElement txt_TestType;
		@FindBy(xpath="//div[@class='k-list-content']//ul//li")List<WebElement> list_TestType;
		@FindBy(xpath="//input[@placeholder='Enter Duration (minutes)']")WebElement txt_duration;
		@FindBy(xpath="//*[text()='Submit']")WebElement btn_submit_Family;
		@FindBy(xpath="//*[text()='Cancel']")WebElement btn_cancelFamily;
		@FindBy(xpath="//input[@placeholder='Enter Sequence']")WebElement txt_sequence;
		
		@FindBy(xpath = "//img[@src='assets/sgvs/correct.svg']")
		WebElement btn_Yes;
		@FindBy(xpath = "//img[@src='assets/sgvs/cancel.svg']")
		WebElement btn_No;
		@FindBy(xpath="//span[text()='Add New Test']")WebElement btn_AddNewTest;
		@FindBy(xpath="//div[@class='container-fluid ng-tns-c385-23 ng-star-inserted']//img[@src='assets/sgvs/edit-2.svg' and @alt='edit']")WebElement btn_Edit;
		@FindBy(xpath="//div[@class='container-fluid ng-tns-c385-23 ng-star-inserted']//img[@src='assets/sgvs/recert-trash.svg' and @alt='trash']")WebElement btn_Delete;
		
		
		public void set_FamilyName(String value)
		{
			txt_FamilyCode.sendKeys(value);
		}
		
		public void Select_PressureTestCategory(String value)
		{
			txt_PartCategories.sendKeys(value);
					
			for(WebElement option : list_PartCategory)
			{
				if(option.getText().equalsIgnoreCase(value)) {
					//option.click();
					Click_Element(option);
					break;
				}
					
			}
		}
		
		public void Select_TesttypeCategory(String value)
		{
			txt_TestType.sendKeys(value);
					
			for(WebElement option : list_TestType)
			{
				if(option.getText().equalsIgnoreCase(value)) {
					//option.click();
					Click_Element(option);
					break;
				}
					
			}
		}
		
		public void set_Duration(String value)
		{
			txt_duration.sendKeys(value);
		}
		public void set_Sequence(String value)
		{
			txt_sequence.sendKeys(value);
		}
		
		/*
		 * public void selectOptionFromDropdown(WebElement dropdown, By optionsLocator,
		 * String value) { dropdown.click();
		 * 
		 * List<WebElement> options = wait.until(
		 * ExpectedConditions.visibilityOfAllElementsLocatedBy(optionsLocator) );
		 * 
		 * for (WebElement option : options) { if
		 * (option.getText().trim().equalsIgnoreCase(value)) { option.click(); return; }
		 * } }
		 */
		
		public void Click_SubmitFamily()
		{
			Click_Element(btn_submit_Family);
		}
		
		public void Click_CancelFamily()
		{
			Click_Element(btn_cancelFamily);
		}
		
		public void click_Yes()
		{
			btn_Yes.click();
		}
		
		public void click_No()
		{
			btn_No.click();
		}
		
		public void click_AddNewTest()
		{
			btn_AddNewTest.click();
		}
		
		public void click_EditAddNewTest()
		{
			btn_Edit.click();
		}
		
		public void click_DeleteNewTest()
		{
			btn_Delete.click();
		}
}
