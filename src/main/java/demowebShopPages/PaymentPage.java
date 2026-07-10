package demowebShopPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.ReusableClass;

public class PaymentPage extends ReusableClass {
	WebDriver driver;
	
	public PaymentPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(css="input[id='paymentmethod_0']")
	WebElement paymentTypebtn;
	
	@FindBy(css=".payment-method-next-step-button")
	WebElement continuebtn;
	
	@FindBy(css=".payment-info-next-step-button")
	WebElement paymentInfoContinuebtn;
	public ConfirmationPage paymentDetails()
	{
		waitForElementToBeAppear(paymentTypebtn);
		paymentTypebtn.click();
		continuebtn.click();
		waitForElementToBeAppear(paymentInfoContinuebtn);
		paymentInfoContinuebtn.click();
		ConfirmationPage confPage = new ConfirmationPage(driver);
		return confPage;
	}

}
