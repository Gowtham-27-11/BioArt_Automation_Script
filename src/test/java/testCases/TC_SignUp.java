package testCases;

import org.testng.annotations.Test;
import TestBase.BaseClass;
import pageObject.HomePage;
import pageObject.SignUpPage;

public class TC_SignUp extends BaseClass {
	
   

	@Test(groups = {"Master"})
	public void verify_AccountRegistration()  {
		
		logger.info("***** Starting TC_Signup Test *********");
		
		HomePage hp = new HomePage(driver);
		hp.clickLoginLink();
		hp.acceptCookiesIfPresent();
		logger.info("Clicked on MyAccount link ........");
		hp.clickCreateAccountBtn();
		logger.info("Clicked on Register link .......");
		SignUpPage regpage= new SignUpPage(driver);
		
		logger.info("Providing customer detail .....");
	
		regpage.Maritalbtn();
		regpage.FirstName("John");
		regpage.LastName("TestUser");
		regpage.Email(randomeString()+"@gmail.com");// randommail
		String password = randomeAlphaNumeric();
		regpage.Password("Test@"+password);
		regpage.CnfPassword("Test@"+password);
		
		try {
			regpage.DateofBirth("27/11/1999");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		regpage.Gen();
		regpage.MobileNum("8072996" + randomeNumeric().substring(0,3));
		
		
		/*logger.info("Validating expected message");
		
		String cofMesg = regpage.getConfirmationMessage();
		Assert.assertEquals(cofMesg, "Your Account Has Been Created!");
		
		}*/
		
		/*catch (Exception e) {
		    logger.error("Test Failed.... " + e.getMessage());
		    e.printStackTrace(); // <-- helps you see the exact cause
		    Assert.fail();
		}*/
}
}