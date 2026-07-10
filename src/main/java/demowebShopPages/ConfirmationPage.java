package demowebShopPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.ReusableClass;

public class ConfirmationPage extends ReusableClass {
     WebDriver driver;
	
	public ConfirmationPage(WebDriver driver) 
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(css=".confirm-order-next-step-button")
	WebElement continuebtn;

	public void confirmationDetails()
	{
		waitForElementToBeAppear(continuebtn);
		continuebtn.click();
	}
}
