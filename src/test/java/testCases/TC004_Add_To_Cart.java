package testCases;

import org.testng.annotations.Test;
import TestBase.BaseClass;
import pageObject.AddToBagPage;
import pageObject.HomePage;
import pageObject.LoginPage;

public class TC004_Add_To_Cart extends BaseClass {

    @Test(groups = {"Sanity", "Master"})
    public void Adding_item() throws Exception {
        logger.info("******* Started TC004_Adding Products *****");
     // HomePage
        HomePage hp = new HomePage(driver);
        hp.acceptCookiesIfPresent();
        hp.waitForOverlayToDisappear();

        AddToBagPage bag = new AddToBagPage(driver);
        bag.openProductPage();
        bag.addItemsToBag();
        bag.bag_item();
 
        bag.clickProceedCheckout();
        
        LoginPage lp = new LoginPage(driver);
        lp.enterMobile(p.getProperty("mobile"));
        lp.clickGetOtp();
        Thread.sleep(2000); 
        lp.enterOtp("0000");
        lp.clickContinue();
        Thread.sleep(5000);     
        lp.clickContinue();
        Thread.sleep(3000);

        // CHECK IF MERGE CART POPUP APPEARS
        bag.handleMergeCartPopup();

        // PAYMENT FLOW
        bag.clickProceedToPayment();
        bag.enterContactNumber("8072996795");
        bag.selectUPIPayment();
        bag.enterUpiId("gowtham@okhdfcbank");
        bag.clickUPIPayButton();


        logger.info("******* Finished TC004_Adding Products *****");
    }
}
