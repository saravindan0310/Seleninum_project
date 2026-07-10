package demowebShopPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.ReusableClass;

public class LoginPage extends ReusableClass {
	
	WebDriver driver;
	public LoginPage(WebDriver driver)
	{
		super(driver);
		this.driver= driver;
		PageFactory.initElements(driver,this);
		
	}
	@FindBy(css=".ico-login")
	WebElement headerLoginBtn;
	
	@FindBy(id="Email")
	WebElement email;
	
	@FindBy(id="Password")
	WebElement pwd;
	
	@FindBy(css=".login-button")
	WebElement loginBtn;
	
	public ProductPage loginDetails(String emailId, String password)
	{
		headerLoginBtn.click();
		email.sendKeys(emailId);
		pwd.sendKeys(password);
		loginBtn.click();
		ProductPage product = new ProductPage(driver);
		return product;
	}
	public void goToUrl()
	{
		driver.get("https://demowebshop.tricentis.com/");
	}

}
