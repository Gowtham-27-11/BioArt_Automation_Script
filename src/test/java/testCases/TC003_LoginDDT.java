package testCases;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.Test;
import TestBase.BaseClass;
import pageObject.HomePage;
import pageObject.LoginPage;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass {

    @Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class, groups = "DataDriven")
    public void verify_LoginDDT(String mobile, String otp, String exp) {

        logger.info("******* Started TC003_LoginDDT ***** ");

        try {
            // Open Login Popup
            HomePage hp = new HomePage(driver);
            hp.clickLoginLink();

            // LOGIN PAGE
            LoginPage lo = new LoginPage(driver);
            lo.enterMobile(mobile);
            lo.clickGetOtp();
            lo.enterOtp(otp);
            lo.clickContinue();

            // CHECK LOGIN SUCCESS BY VERIFYING PROFILE BUTTON
            boolean loginSuccess = hp.isProfileButtonVisible();

            // VALID CASE
            if (exp.equalsIgnoreCase("Valid")) {

                if (loginSuccess) {
                    Assert.assertTrue(true, "Login succeeded for valid data.");

                    // Logout steps
                    hp.ProfileBtn();
                    JavascriptExecutor js = (JavascriptExecutor) driver;
                    js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
                    hp.clickLogoutBtn();
                    hp.clickConfirmLogoutBtn();

                } else {
                    Assert.fail("Login FAILED for valid credentials.");
                }
            }

            // INVALID CASE
            else if (exp.equalsIgnoreCase("Invalid")) {

                if (loginSuccess) {
                    // Logout to reset
                    hp.ProfileBtn();
                    JavascriptExecutor js = (JavascriptExecutor) driver;
                    js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
                    hp.clickLogoutBtn();
                    hp.clickConfirmLogoutBtn();

                    Assert.fail("Login unexpectedly succeeded for INVALID credentials.");
                } else {
                    Assert.assertTrue(true, "Login failed for invalid credentials as expected.");
                }
            }

        } catch (Exception e) {
            Assert.fail("Test case failed due to exception: " + e.getMessage());
        } finally {
            driver.navigate().to(p.getProperty("appURL")); // reset
        }

        logger.info("******* Finished TC003_LoginDDT ***** ");
    }
}
