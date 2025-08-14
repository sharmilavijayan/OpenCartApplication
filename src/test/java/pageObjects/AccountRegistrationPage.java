package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage {
	WebDriver driver;
	
	 public AccountRegistrationPage(WebDriver driver)
	{
		super(driver);
	}
	 
	 @FindBy(xpath="//input[@id='input-firstname']")
	 WebElement txt_firstname;
	 
	 @FindBy(xpath="//input[@id='input-lastname']")
	 WebElement txt_lastname;
	 
	 @FindBy(xpath="//input[@id='input-email']")
	 WebElement txt_email;
	 
	 @FindBy(xpath="//input[@id='input-telephone']")
	 WebElement txt_telephone;
	 
	 @FindBy(xpath="//input[@id='input-password']")
	 WebElement txt_password;
	 
	 @FindBy(xpath="//input[@id='input-confirm']")
	 WebElement txt_confirmpassword;
	 
	 @FindBy(xpath="//input[@name='agree']")
	 WebElement chk_policy;
	 
	 @FindBy(xpath="//input[@value='Continue']")
	 WebElement btn_continue;

	 @FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
	 WebElement msg_confirmation;
	 
	 
	 public void setFirstname(String fname)
	 {
		 txt_firstname.sendKeys(fname);
	 }
	 
	 public void setLastname(String lname)
	 {
		 txt_lastname.sendKeys(lname);
	 }
	 
	 public void setemail(String email)
	 {
		 txt_email.sendKeys(email);
	 }
	 
	 public void setTelephone(String phone)
	 {
		 txt_telephone.sendKeys(phone);
	 }
	 
	 public void setpassword(String pwd)
	 {
		 txt_password.sendKeys(pwd);
	 }
	 
	 public void setconfirmpassword(String pwd)
	 {
		 txt_confirmpassword.sendKeys(pwd);
	 }
	 
	 public void setpolicychkbox()
	 {
		 chk_policy.click();
	 }
	 
	 public void clickcontinuebtn()
	 {
		 btn_continue.click();
	 }
	 
	 public String getConfirmationmsg()
	 {
		 try {
			 return msg_confirmation.getText();
		 }
		 catch(Exception e)
		 {
			 return e.getMessage();
		 }
	 }

}
