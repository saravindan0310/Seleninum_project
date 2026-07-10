package demowebShopPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import genericUtility.ReusableClass;

public class CheckoutPage extends ReusableClass{
	
	WebDriver driver;
	public CheckoutPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(id="BillingNewAddress_CountryId")
	WebElement billingAddress;
	
	@FindBy(id="BillingNewAddress_City")
	WebElement city;
	
	@FindBy(id="BillingNewAddress_Address1")
	WebElement address;
	
	@FindBy(id="BillingNewAddress_ZipPostalCode")
	WebElement pincode;
	
	@FindBy(id="BillingNewAddress_PhoneNumber")
	WebElement phoneNumber;
	
	@FindBy(css="input[class='button-1 new-address-next-step-button']")
	WebElement continuebtn;
	
	public BillingAddressPage checkoutDetails(String cityName, String address1, String code, String phno)
	{
//	    Select country = new Select(billingAddress);
//	    country.selectByValue("41"); 
//		city.sendKeys(cityName);
//		address.sendKeys(address1);
//		pincode.sendKeys(code);
//		phoneNumber.sendKeys(phno);
		continuebtn.click();
		BillingAddressPage bill = new BillingAddressPage(driver);
		return bill;
	}
	

}
