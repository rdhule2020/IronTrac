package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PartCategoriesPage extends BasePage {

	public PartCategoriesPage(WebDriver driver) {
		super(driver);

	}

	// Nominal Size

	@FindBy(xpath = "//span[text()='Nominal Size']")
	WebElement tab_NominalSize;
	@FindBy(xpath = "//span[@class='k-button-text']//span[text()='Add New']")
	WebElement btn_AddNewNS;

	public void Expand_NominalSize() {
		Click_Element(tab_NominalSize);
	}

	public void Click_AddNewNS() {
		Click_Element(btn_AddNewNS);
	}

	// Family
	@FindBy(xpath = "//span[text()='Family Code']")
	WebElement tab_FamilyCode;
	@FindBy(xpath = "//span[text()='Add New']")
	WebElement btn_AddNewFamily;

	public void Expand_Family() {
		Click_Element(tab_FamilyCode);
	}

	public void Click_AddNewFamily() {
		Click_Element(btn_AddNewFamily);
	}

	// Style
	@FindBy(xpath = "//span[text()='Style']")
	WebElement tab_Style;
	@FindBy(xpath = "//span[text()='Add New']")
	WebElement btn_AddNewStyle;

	public void Expand_Style() {
		Click_Element(tab_Style);
	}

	public void click_AddNewStyle() {
		Click_Element(btn_AddNewStyle);
	}

	// Manufacturer

	@FindBy(xpath = "//span[text()='Manufacturer']")
	WebElement tab_Manufacturer;
	@FindBy(xpath = "//span[text()='Add New']")
	WebElement btn_AddNewManufacturer;

	public void expand_Manufacturer() {
		Click_Element(tab_Manufacturer);
	}

	public void click_AddNewManufacturer() {
		Click_Element(btn_AddNewManufacturer);
	}

	// Degree

	@FindBy(xpath = "//span[text()='Degree']")
	WebElement tab_Degree;
	@FindBy(xpath = "//span[text()='Add New']")
	WebElement btn_AddNewDrgee;

	public void expand_Degree() {
		Click_Element(tab_Degree);
	}

	public void click_AddNewDegree() {
		Click_Element(btn_AddNewDrgee);
	}

	// Length
	@FindBy(xpath = "//span[text()='Length']")
	WebElement tab_Length;
	@FindBy(xpath = "//span[text()='Add New']")
	WebElement btn_AddNewLength;

	public void expand_Length() {
		Click_Element(tab_Length);
	}

	public void click_AddNewLength() {
		Click_Element(btn_AddNewLength);
	}

	// Service
	@FindBy(xpath = "//span[text()='Service']")
	WebElement tab_Service;
	@FindBy(xpath = "//span[text()='Add New']")
	WebElement btn_AddNewService;

	public void expand_Service() {
		Click_Element(tab_Service);
	}

	public void click_AddNewService() {
		Click_Element(btn_AddNewService);
	}

	// CWP
	@FindBy(xpath = "//span[text()='CWP']")
	WebElement tcb_CWP;
	@FindBy(xpath = "//span[text()='Add New']")
	WebElement btn_AddNewCWP;

	public void expand_CWP() {
		Click_Element(tcb_CWP);
	}

	public void click_AddNewCWP() {
		Click_Element(btn_AddNewCWP);
	}

	// OD
	@FindBy(xpath = "//span[text()='OD']")
	WebElement tcb_OD;
	@FindBy(xpath = "//span[text()='Add New']")
	WebElement btn_AddNewOD;

	public void expand_OD() {
		Click_Element(tcb_OD);
	}

	public void click_AddNewOD() {
		Click_Element(btn_AddNewOD);
	}

	// ID
	@FindBy(xpath = "//span[text()='ID']")
	WebElement tcb_ID;
	@FindBy(xpath = "//span[text()='Add New']")
	WebElement btn_AddNewID;

	public void expand_ID() {
		Click_Element(tcb_ID);
	}

	public void click_AddNewID() {
		Click_Element(btn_AddNewID);
	}

	// End Connection Size
	@FindBy(xpath = "//span[text()='End Connection Size']")
	WebElement tcb_EndConnectionSize;
	@FindBy(xpath = "//span[text()='Add New']")
	WebElement btn_AddNewEndConnectionSize;

	public void expand_EndConnectionSize() {
		Click_Element(tcb_EndConnectionSize);
	}

	public void click_AddNewEndConnectionSize() {
		Click_Element(btn_AddNewEndConnectionSize);
	}

	// End Confiuration
	@FindBy(xpath = "//span[text()='End Configuration']")
	WebElement tab_EndConfiguration;
	@FindBy(xpath = "//span[text()='Add New']")
	WebElement btn_EndConfiguration;

	public void expand_EndConfiguration() {
		Click_Element(tab_EndConfiguration);
	}

	public void click_AddNewEndConfiguration() {
		Click_Element(btn_EndConfiguration);
	}

	// End Connection
	@FindBy(xpath = "//span[text()='End Connection']")
	WebElement tab_EndConnection;
	@FindBy(xpath = "//span[text()='Add New']")
	WebElement btn_EndConnection;

	public void expand_EndConnection() {
		Click_Element(tab_EndConnection);
	}

	public void click_AddNewEndConnection() {
		Click_Element(btn_EndConnection);
	}

}
