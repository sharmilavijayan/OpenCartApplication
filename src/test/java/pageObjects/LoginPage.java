package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
	WebDriver driver;
	
	
	public LoginPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//input[@id='input-email']")
	WebElement txt_email;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement txt_password;
	
	@FindBy(xpath="//input[@value='Login']")
	WebElement btn_Login;
	
	public void setemail(String email)
	{
		txt_email.sendKeys(email);
	}

	public void setpassword(String pwd)
	{
		txt_password.sendKeys(pwd);
	}
	
	public void clickLogn()
	{
		btn_Login.click();;
	}

}
