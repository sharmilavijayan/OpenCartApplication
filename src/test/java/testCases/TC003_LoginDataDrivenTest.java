package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDataDrivenTest extends BaseClass{
	
	
	@Test(dataProvider="LoginData", dataProviderClass= DataProviders.class,groups={"DataDriven"})
	public void verify_LoginDataDriven(String email,String pwd,String exp)
	{
		logger.info("************Started TC003_TC003_LoginDataDrivenTest*******************");
		try
		{
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		LoginPage lp = new LoginPage(driver);
		lp.setemail(email);
		lp.setpassword(pwd);
		lp.clickLogn();
		
		MyAccountPage macc = new MyAccountPage(driver);
		boolean targetpage = macc.myaccountpageexists();
		
		//Data valid - login success(Test Pass) and login fail (Test Fail)
		// Data invalid - login fail (Test Pass) and login success(Test Fail)
		
		if(exp.equalsIgnoreCase("Valid"))
		{
			if(targetpage==true)
			{
				macc.clickLogout();
				Assert.assertTrue(true);
			}
			else {
				Assert.assertTrue(false);
			}
		}
		if(exp.equalsIgnoreCase("Invalid"))
		{
			if(targetpage==true)
			{	
				macc.clickLogout();
				Assert.assertTrue(false);
			}
			else {
							
				Assert.assertTrue(true);
			}
		}
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		
		logger.info("************Ended TC003_TC003_LoginDataDrivenTest*******************");
	}

}
