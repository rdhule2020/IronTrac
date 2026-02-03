package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ListPage extends BasePage{

	public ListPage(WebDriver driver) {
		super(driver);
	}
	
	
	private By btn_NewList = By.xpath("//span[text()='New List']");
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	//Methods
	
	public void click_NewListButton()
	{
		click(btn_NewList);
	}
	
	
	
	
}
