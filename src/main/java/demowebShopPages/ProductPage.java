package demowebShopPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.ReusableClass;

public class ProductPage extends ReusableClass{
	
	WebDriver driver;
	public ProductPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(css="h2 a[href='/141-inch-laptop']")
	WebElement laptop;
	
	@FindBy(css="input[id=add-to-cart-button-31]")
	WebElement addToCart;
	
	public ShoppingCartPage productCatalogue() throws Throwable
	{
		waitForElementToBeAppear(laptop);
		laptop.click();
		waitForElementToBeAppear(addToCart);
		addToCart.click();
		ShoppingCartPage cart =  new ShoppingCartPage(driver);
		return cart;
	}

}
