package pageObjects;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage extends BasePage
{
	//constructor
	 
	public HomePage(WebDriver driver)
	{
		super(driver); 
	}
	
	//locators
	
	//Link - My Account
	@FindBy(xpath = "//i[@class='fa-solid fa-user']")
	WebElement link_MyAccount;
	
	//Link - Login
	@FindBy(xpath ="//a[normalize-space()='Login']")
	WebElement link_Login;
	
	
	//action methods
	
	public void clickMyAccount()
	{
		link_MyAccount.click();
	}
	
	public void goToLogin()
	{
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
	    wait.until(ExpectedConditions.elementToBeClickable(link_Login)).click();
	}

}
