package pageObject;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddToBagPage extends BasePage {

    String[] itemsNeeded = {
            "Ultra Radiance Moisturiser",
            "Quinoa Protein Shampoo",
            "Quinoa Protein Hair Masque",
            "Radiant Glow Vitamin C Serum"
    };

    public AddToBagPage(WebDriver driver) throws InterruptedException {
        super(driver);
    }

    By productLink = By.xpath("//a[@href='/products']");
    By bag_click = By.xpath("//button[@aria-label='Open shopping bag'][@type='button']");
    By proceedCheckout = By.xpath("//button[@aria-label='Proceed to checkout']");
    By mobileInput = By.xpath("//input[@id='mobile-_r_9_']");
    By proceedPaymentBtn = By.xpath("//button[text()='Proceed To Payment']");
    By contactNumber = By.xpath("//input[@data-testid='contactNumber']");
    By continueBtn = By.xpath("//button[text()='Continue']");
    By upiOption = By.xpath("(//div[@data-value='upi'])[1]");
    By upiInput = By.xpath("//input[@placeholder='example@okhdfcbank']");
    By proceedUPIBtn = By.xpath("//button[contains(text(),'Pay') or contains(text(),'Verify')]");



    // ⭐ OPEN PRODUCT PAGE — NO DELAY
    public void openProductPage() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));

        WebElement link = driver.findElement(productLink);

        // FORCE CLICK IMMEDIATELY
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", link);

        // Now wait for product listing
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("(//h3[contains(@class,'font-semibold')])[1]")
        ));

        System.out.println("✔ Products page loaded instantly");
    }

    public void addItemsToBag() throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        List<String> itemsNeededList = Arrays.asList(itemsNeeded);

        for (String item : itemsNeededList) {

            try {

                By productNameXpath = By.xpath("//h3[contains(normalize-space(),'" + item + "')]");
                WebElement productNameElement = wait.until(
                        ExpectedConditions.visibilityOfElementLocated(productNameXpath)
                );

                js.executeScript(
                        "arguments[0].scrollIntoView({behavior:'auto', block:'center'});",
                        productNameElement
                );

                Thread.sleep(500);

                String addBtnXpath =
                        "//h3[contains(normalize-space(),'" + item + "')]" +
                        "/ancestor::div[contains(@class,'flex')]" +
                        "//button[contains(text(),'Add to Bag')]";

                WebElement addButton = wait.until(
                        ExpectedConditions.elementToBeClickable(By.xpath(addBtnXpath))
                );

                js.executeScript("arguments[0].click();", addButton);

                System.out.println("✔ Added to Bag: " + item);

            } catch (Exception e) {
                System.out.println("❌ Could not add item: " + item);
            }
        }
    }

    public void bag_item() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement bag = wait.until(ExpectedConditions.elementToBeClickable(bag_click));
        bag.click();
    }
    public void clickProceedCheckout() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement checkoutBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[@aria-label='Proceed to checkout']")
                )
        );

        checkoutBtn.click();
        System.out.println("✔ Proceed to checkout clicked");
    }
    public void enterMobileNumber() {
        WebElement mobileField = driver.findElement(By.xpath("//input[@id='mobile-_r_9_']"));
        mobileField.sendKeys("8072996795");
    }
    public void clickProceedToPayment() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(proceedPaymentBtn)).click();
            System.out.println("Clicked Proceed To Payment");
        } catch (Exception e) {
            System.out.println("Proceed To Payment button not found: " + e.getMessage());
        }
    }
    
    public void handleMergeCartPopup() {
    	// HANDLE MERGE POPUP
    	try {
    	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    	    WebElement mergeBtn = wait.until(
    	        ExpectedConditions.visibilityOfElementLocated(
    	            By.xpath("//button[normalize-space()='Yes, Merge']")
    	        )
    	    );

    	    // Wait until clickable
    	    wait.until(ExpectedConditions.elementToBeClickable(mergeBtn));

    	    // JavaScript click
    	    JavascriptExecutor js = (JavascriptExecutor) driver;
    	    js.executeScript("arguments[0].click();", mergeBtn);

    	    System.out.println("✔ Merge cart popup handled with JS click");

    	    Thread.sleep(2000); // small buffer
    	} 
    	catch (Exception e) {
    		
    		System.out.println("ℹ Merge popup not displayed");
    	}
    }

    public void enterContactNumber(String number) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement ph = wait.until(ExpectedConditions.visibilityOfElementLocated(contactNumber));
        ph.clear();
        ph.sendKeys(number);
        System.out.println("Entered contact number");
    }

    public void selectUPIPayment() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(upiOption)).click();
        System.out.println("Selected UPI option");
    }

    public void enterUpiId(String upi) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(upiInput));
        input.clear();
        input.sendKeys(upi);
        System.out.println("Entered UPI ID");
    }

    public void clickUPIPayButton() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(proceedUPIBtn)).click();
            System.out.println("Clicked Pay / Verify UPI button");
        } catch(Exception e) {
            System.out.println("UPI Pay/Verify button not visible, skipping...");
        }
    }

    

       
    
}
