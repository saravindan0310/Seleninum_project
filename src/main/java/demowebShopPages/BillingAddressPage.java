package demowebShopPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import genericUtility.ReusableClass;

public class BillingAddressPage extends ReusableClass{
	
	WebDriver driver;
	public BillingAddressPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(css="input[class='button-1 new-address-next-step-button']")
	WebElement continuebtn;
	
	@FindBy(id="billing_address_id")
	WebElement addressBar;
	
	
	public ShippingAddressPage  billingPage()
	{
//		Select address = new Select(addressBar);
//		address.selectByVisibleText("Aravindan S, No.14 siva nagar, chidambaram 608401, India");
		waitForElementToBeAppear(continuebtn);
		continuebtn.click();
		ShippingAddressPage shipping = new ShippingAddressPage(driver);
		return shipping;
	}

}
