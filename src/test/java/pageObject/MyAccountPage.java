package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MyAccountPage extends BasePage {

    public MyAccountPage(WebDriver driver) {
        super(driver);
    }

    // Profile icon (always present after login)
    By profileIcon = By.xpath("//button[@class='flex items-center gap-1 hover:underline focus:outline-none']");
    By profile_name = By.xpath("(//span[@class=\"hidden sm:inline\"])[1]");
    
    

    // Dropdown items
    By profileTxt = By.xpath("//button[normalize-space()='Profile']");
    By logoutBtn  = By.xpath("//button[@role='menuitem'][text()='Logout']");

    // get any username dynamically
    public boolean isMyAccountPageExists() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement profile = wait.until(ExpectedConditions.visibilityOfElementLocated(profileIcon));
            return profile.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Get logged-in username dynamically
    public String getLoggedInUserName() {
        try {
            return driver.findElement(profile_name).getText();
        } catch (Exception e) {
            return null;
        }
    }

    // Single method for logout
    public void clickLogout() {
        try {
            driver.findElement(profileIcon).click(); // open dropdown
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.elementToBeClickable(logoutBtn)).click();
        } catch (Exception e) {
            System.out.println("Logout failed: " + e.getMessage());
        }
    }
}