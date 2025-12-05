package pageObject;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class SignUpPage extends BasePage {
    WebDriverWait wait;

    public SignUpPage(WebDriver driver) {
        super(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    
    By marital = By.xpath("//input[@value='mr'][@type='radio']");
    By First = By.xpath("//input[@id='input-_r_4_'][@placeholder=' ']");
    By Last = By.xpath("//input[@id='input-_r_5_'][@placeholder=' ']");
    By Email = By.xpath("//input[@id='input-_r_6_']");
    By Passwd = By.xpath("//input[@placeholder=' '][@label='Password']");
    By cfmPass = By.xpath("//input[@placeholder=' '][@label='Confirm Password']");
    By Dob = By.xpath("//input[@placeholder=' ']/following::label[@for='date-_r_6_']");
    By Gender = By.xpath("//input[@name='gender'][@value='male']");
    By Mobile = By.xpath("//input[@placeholder=' '][@inputmode='numeric']");
    By opt_chekbox = By.xpath("//input[@class='accent-text-dynamic-content w-3 h-3 md:w-4 md:h-4'][@type='checkbox']");
    By Create_btn = By.xpath("//button[text()='CREATE ACCOUNT']");

    public void Maritalbtn() {
        wait.until(ExpectedConditions.elementToBeClickable(marital)).click();
    }
    public void FirstName(String fname) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(First)).sendKeys(fname);
    }
    public void LastName(String lname) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(Last)).sendKeys(lname);
    }
    public void Email(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(Email)).sendKeys(email);
    }
    public void Password(String pwd) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(Passwd)).sendKeys(pwd);
    }
    public void CnfPassword(String cnfpwd) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cfmPass)).sendKeys(cnfpwd);
    }
    public void DateofBirth(String date) throws InterruptedException {
    	WebElement dob = driver.findElement(Dob);
    	dob.sendKeys(date);  	
    }
    public void Gen() {
        wait.until(ExpectedConditions.elementToBeClickable(Gender)).click();
    }
    public void MobileNum(String teleph) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(Mobile)).sendKeys(teleph);
    }
    public void opt_chekbox() {
        wait.until(ExpectedConditions.elementToBeClickable(opt_chekbox)).click();
    }
    public void CreateBtn() {
        wait.until(ExpectedConditions.elementToBeClickable(Create_btn)).click();
    }
}












