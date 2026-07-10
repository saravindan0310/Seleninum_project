package basetest;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import demowebShopPages.LoginPage;

public class BaseTest {
	
	public WebDriver driver;
	
	public LoginPage login;
	
	@BeforeMethod
	public void getDriver() throws Throwable
	{
		Properties prop = new Properties();
		FileInputStream file = new FileInputStream("D:\\Eclipse-WorkSpace\\FrameworkTask\\src\\test\\java\\DataProvider\\GlobalData.properties");
		prop.load(file);
	    String browserName = prop.getProperty("browser");
	    
	    if(browserName.equalsIgnoreCase("chrome"))
	    {
	    	driver = new ChromeDriver();
	    }
	    else if(browserName.equalsIgnoreCase("edge"))
	    {
	    	driver = new EdgeDriver();
	    }
	    else
	    {
	    	driver = new FirefoxDriver();
	    }
	    
	    driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
	}
	@BeforeMethod(alwaysRun = true)
	public LoginPage launchApplication() throws Throwable
	{
		login = new LoginPage(driver);
		login.goToUrl();
		return login;
		
	}
	
	//@AfterMethod
	public void close()
	{
		driver.close();
	}

}
