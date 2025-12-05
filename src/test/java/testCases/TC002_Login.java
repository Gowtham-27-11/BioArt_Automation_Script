package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import TestBase.BaseClass;
import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.MyAccountPage;

public class TC002_Login extends BaseClass {

    @Test(groups = {"Sanity", "Master"})
    public void verifyLogin() throws InterruptedException {
        logger.info("******** Starting TC002_Login ********");

        
            // HomePage
            HomePage hp = new HomePage(driver);
            hp.clickLoginLink();  // opens login popup/modal/page

            // Login Page
            LoginPage lp = new LoginPage(driver);

            // If login is inside an iframe, uncomment:
            // lp.switchToLoginFrame();

            // Enter mobile and OTP
            lp.enterMobile(p.getProperty("mobile"));
            lp.clickGetOtp();
            
            // Add explicit wait for OTP inputs to be visible if required
            Thread.sleep(2000); // only for demo; replace with proper wait in production

            lp.enterOtp("0001");
            lp.clickContinue();
         
        }
}
