package pageObject;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage extends BasePage {

    WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        super(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // LOCATORS
    private By mobLogin = By.xpath("//input[contains(@placeholder,'mobile') or contains(@id,'mobile')]");

    private By submitOtp = By.xpath("//button[contains(@class,'btn') and (text()='GET OTP' or contains(text(),'OTP'))]");
    
    private By continueBtn = By.xpath("//button[normalize-space(text())='CONTINUE']");
    
    By welcomeText = By.xpath("//h4[contains(text(),'BioArt redefines wellness with sustainable innovation!')]");

    
    public void enterMobile(String mobile) {
        WebElement mob = wait.until(ExpectedConditions.visibilityOfElementLocated(mobLogin));
        mob.clear();
        mob.sendKeys(mobile);
    }

  
    public void clickGetOtp() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(submitOtp));
        btn.click();
    }

    public void enterOtp(String otp) {

        List<WebElement> otpInputs = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.xpath("//input[@inputmode='numeric' and @maxlength='1']")
                )
        );

        for (int i = 0; i < otp.length(); i++) {
            otpInputs.get(i).clear();
            otpInputs.get(i).sendKeys(String.valueOf(otp.charAt(i)));
        }
    }

    public void clickContinue() {
        WebElement cont = wait.until(ExpectedConditions.elementToBeClickable(continueBtn));
        cont.click();
    }
    
}
