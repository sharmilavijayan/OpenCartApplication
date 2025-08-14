package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistration extends BaseClass {
	
	
	
	@Test(groups={"Sanity","Master"})
	public void verify_account_registration()
	{
		logger.info("**********Starting the test*********");
		
		try {
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		hp.clickRegister();
		
		
		AccountRegistrationPage regpage= new AccountRegistrationPage(driver);
		regpage.setFirstname(randomString());
		regpage.setLastname(randomString());
		regpage.setemail(randomString()+"@gmail.com");
		regpage.setTelephone(randomnumber());
		
		String pwd = randomalphanumeric();
		regpage.setpassword(pwd);
		regpage.setconfirmpassword(pwd);
		
		regpage.setpolicychkbox();
		regpage.clickcontinuebtn();
		
		logger.info("**********Validating the message*********");
		String confirmmsg = regpage.getConfirmationmsg();
		
		if(confirmmsg.equals("Your Account Has Been Created!"))
		{
			Assert.assertTrue(true);
		}
		else
		{
			logger.info("**********Test Failed*********");
			logger.info("**********Test Debug*********");
			Assert.assertTrue(false);
		}
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		logger.info("**********Test Completed*********");
	}

	
	
}
