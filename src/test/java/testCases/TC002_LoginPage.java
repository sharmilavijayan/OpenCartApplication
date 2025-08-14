package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginPage extends BaseClass {
	
	@Test(groups={"Regression","Master"})
	public void VerifyLogin() {
		
		logger.info("************Started TC002_LoginPage*******************");
		try {
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		LoginPage lp = new LoginPage(driver);
		lp.setemail(p.getProperty("email"));
		lp.setpassword(p.getProperty("password"));
		lp.clickLogn();
		
		MyAccountPage macc = new MyAccountPage(driver);
		boolean targetheader= macc.myaccountpageexists();
		Assert.assertEquals(true, targetheader, "Test Failed");
		}
		catch(Exception e) {
			Assert.fail("Test failed");
		}
		
		logger.info("************Finished  TC002_LoginPage*******************");
		
	}

}
