package demowebShopPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import genericUtility.ReusableClass;

public class ShoppingCartPage extends ReusableClass {
	
	WebDriver driver;
	public ShoppingCartPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath="//span[text()='Shopping cart']")
	WebElement shoppingCartBtn;
	
	@FindBy(name="discountcouponcode")
	WebElement discountField;
	
	@FindBy(name="giftcardcouponcode")
	WebElement giftCode;
	
	@FindBy(id="CountryId")
	WebElement selectCountry;

	@FindBy(css="option[value='41']")
	WebElement option;
	
	@FindBy(id="termsofservice")
	WebElement termsAndConditions;
	
	@FindBy(id="checkout")
	WebElement checkout;
	public CheckoutPage cartDetails(String discount, String gift)
	{
		    waitForElementToBeAppear(shoppingCartBtn);
		    shoppingCartBtn.click();
		    waitForElementToBeAppear(discountField);
		    discountField.sendKeys(discount);
		    giftCode.sendKeys(gift);
		   
		    Select select = new Select(selectCountry);
		    select.selectByVisibleText("India");
		    
		    option.click();
		    termsAndConditions.click();
		    checkout.click();
		    CheckoutPage checkout = new CheckoutPage(driver);
		    return checkout;
		}
	

}
