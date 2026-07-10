package demowebShopPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.ReusableClass;

public class ShippingAddressPage extends ReusableClass {
	
	WebDriver driver;
	public ShippingAddressPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(id="PickUpInStore")
	WebElement shippingAddressCheckBox;
	
	@FindBy(xpath="//div[@id='shipping-buttons-container']//input")
	WebElement continuebtn;
	
	public PaymentPage shippingAddress()
	{
		shippingAddressCheckBox.click();
		continuebtn.click();
		PaymentPage payment = new PaymentPage(driver);
		return payment;
	}

}
