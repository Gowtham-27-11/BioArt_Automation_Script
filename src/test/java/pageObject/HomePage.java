package pageObject;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage extends BasePage {

    private WebDriverWait wait;

    public HomePage(WebDriver driver) {
        super(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // 🔹 Locators
    By cookieAccept = By.xpath("//button[contains(text(),'Accept') or contains(text(),'Continue')]");
    By loginLink = By.xpath("//span[normalize-space()='Login']");
    By cookiebutton=By.xpath("//button[text()='Accept & Continue']");
    By createAccountBtn = By.xpath("//button[normalize-space()='CREATE ACCOUNT']");
 // By loginBtn = By.xpath("//button[normalize-space()='SIGN IN']");
    By Profile = By.xpath("//button[@class='flex items-center gap-1 focus:outline-none text-text-textwhite'][@aria-label='Profile']");
    By BrandStory= By.xpath("//a[@href='/brand-story'][@class='text-text-mainheading']");
    By logoutBtn = By.xpath("//button[normalize-space()='LOGOUT']");
    By cfmlgout = By.xpath("//button[normalize-space()='Yes, Logout']");
    By contactus = By.xpath("//a[normalize-space()='Contact us']");
  
    
  //  private By overlay = By.xpath("//div[contains(@class,'fixed inset-0')]");

    
    public void acceptCookiesIfPresent() {
        try {
            WebElement cookie = wait.until(ExpectedConditions.elementToBeClickable(cookieAccept));
            cookie.click();
        } catch (Exception e) {
            System.out.println("No cookie popup found.");
        }
    }
    public void waitForOverlayToDisappear() {
        try {
        	wait.until(ExpectedConditions.elementToBeClickable(cookiebutton)).click();;
     //       wait.until(ExpectedConditions.invisibilityOfElementLocated(overlay));
        } catch (TimeoutException e) {
            System.out.println("No overlay found or it disappeared already.");
        }
    }

 
    public void clickLoginLink() {
        waitForOverlayToDisappear();
        try {
            WebElement loginElement = wait.until(ExpectedConditions.elementToBeClickable(loginLink));
            loginElement.click();
        } catch (ElementClickInterceptedException e) {
            System.out.println("Login link was intercepted — retrying with JavaScript click...");
            WebElement loginElement = driver.findElement(loginLink);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", loginElement);
        }
    }

   
    public void clickCreateAccountBtn() {
        try {
            WebElement createElement = wait.until(ExpectedConditions.elementToBeClickable(createAccountBtn));
            createElement.click();
        } catch (TimeoutException e) {
            throw new RuntimeException("Create Account button not found or not clickable.");
        }
    }


    
    public void ProfileBtn() {
        try {
            WebElement ProfileElement = wait.until(ExpectedConditions.elementToBeClickable(Profile));
            ProfileElement.click();
        } catch (TimeoutException e) {
            throw new RuntimeException("Profile button not found or not clickable.");
        }
    }

   
    public void clickLogoutBtn() {
        try {
            WebElement logoutElement = wait.until(ExpectedConditions.elementToBeClickable(logoutBtn));
            logoutElement.click();
        } catch (TimeoutException e) {
            throw new RuntimeException("Logout button not found or not clickable.");
        }
    }
    

    
    public void clickConfirmLogoutBtn() {
        try {
            WebElement confirmLogout = wait.until(ExpectedConditions.elementToBeClickable(cfmlgout));
            confirmLogout.click();
            System.out.println("Clicked on 'Yes, Logout' button successfully.");
        } catch (TimeoutException e) {
            throw new RuntimeException("'Yes, Logout' confirmation button not found or not clickable.");
        }
    }
    
    public boolean isProfileButtonVisible() {
        try {
            return driver.findElement(By.xpath("//span[normalize-space()='Profile']")).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickContactUs() {
        driver.findElement(contactus).click();
    }
}
