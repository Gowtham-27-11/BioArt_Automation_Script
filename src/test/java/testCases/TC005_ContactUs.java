package testCases;

import java.awt.Robot;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;

import TestBase.BaseClass;
import pageObject.AddToBagPage;
import pageObject.ContactUsPage;
import pageObject.HomePage;

public class TC005_ContactUs extends BaseClass {

	@Test(groups = {"Sanity", "Master"})
	public void Adding_item() throws Exception {

	    logger.info("******* Started TC005_Contact_details *****");

	    HomePage hp = new HomePage(driver);
	    hp.acceptCookiesIfPresent();
	    hp.waitForOverlayToDisappear();

	    // Scroll to footer
	    ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
	    hp.clickContactUs();

	    ContactUsPage cont = new ContactUsPage(driver);

	    cont.enterFirstName("Gowtham");
	    cont.enterLastName("Karthick");
	    cont.enterEmail("gowthamvenkatesan2@gmail.com");
	    cont.enterPhone("8072996795");
	    cont.selectPurpose("Others");
	    cont.enterMessage("For testing purpose");
	    cont.clickTerms();
	    cont.clickSendMessage();

	    logger.info("******* Finished TC005_Contact_details *****");
	}

}


