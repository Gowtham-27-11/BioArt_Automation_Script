package pageObject;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class ContactUsPage extends BasePage {

    WebDriverWait wait;

    public ContactUsPage(WebDriver driver) {
        super(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Correct locators
    By firstName = By.xpath("//input[@name='first_name']");
    By lastName = By.xpath("//input[@name='last_name']");
    By email = By.xpath("//input[@name='email']");
    By phone = By.xpath("//input[@name='phone']");
    By purpose = By.xpath("//select[@name='purpose']");
    By message = By.xpath("//textarea[@name='message']");
    By terms = By.id("accept_terms");
    By sendMessage = By.xpath("//button[contains(text(),'SEND MESSAGE')]");

    public void enterFirstName(String val) {
        WebElement e = wait.until(ExpectedConditions.visibilityOfElementLocated(firstName));
        e.clear();
        e.sendKeys(val);
    }

    public void enterLastName(String val) {
        WebElement e = wait.until(ExpectedConditions.visibilityOfElementLocated(lastName));
        e.clear();
        e.sendKeys(val);
    }

    public void enterEmail(String val) {
        WebElement e = wait.until(ExpectedConditions.visibilityOfElementLocated(email));
        e.clear();
        e.sendKeys(val);
    }

    public void enterPhone(String val) {
        WebElement e = wait.until(ExpectedConditions.visibilityOfElementLocated(phone));
        e.clear();
        e.sendKeys(val);
    }

    public void selectPurpose(String val) {
        WebElement e = wait.until(ExpectedConditions.visibilityOfElementLocated(purpose));
        Select s = new Select(e);
        s.selectByVisibleText(val);
    }

    public void enterMessage(String val) {
        WebElement e = wait.until(ExpectedConditions.visibilityOfElementLocated(message));
        e.clear();
        e.sendKeys(val);
    }

    public void clickTerms() {
        wait.until(ExpectedConditions.elementToBeClickable(terms)).click();
    }

    public void clickSendMessage() {
        wait.until(ExpectedConditions.elementToBeClickable(sendMessage)).click();
    }
}
