package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class BillPayPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By fromAccount = By.name("fromAccountId");
    private By sendButton = By.cssSelector("input[value='Send Payment']");
    private By successBox = By.id("billpayResult");
    private By errorBox = By.id("billpayError");

    public BillPayPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void setField(String fieldName, String value) {
        driver.findElement(By.name(fieldName)).clear();
        driver.findElement(By.name(fieldName)).sendKeys(value);
    }

    public void clearField(String fieldName) {
        driver.findElement(By.name(fieldName)).clear();
    }

    public void fillValidDetails() {
        setField("payee.name", "Electricity Board");
        setField("payee.address.street", "1 Power Road");
        setField("payee.address.city", "Delhi");
        setField("payee.address.state", "Delhi");
        setField("payee.address.zipCode", "110001");
        setField("payee.phoneNumber", "9876543210");
        setField("payee.accountNumber", "12345");
        setField("verifyAccount", "12345");
        setField("amount", "50");
    }

    public void send() {
        wait.until(d -> {
            List<WebElement> options = new Select(d.findElement(fromAccount)).getOptions();
            return !options.isEmpty() && !options.get(0).getAttribute("value").isEmpty();
        });
        driver.findElement(sendButton).click();
    }

    public String getOutcome() {
        try {
            return wait.until(d -> {
                if (isShown(d, successBox)) return "SUCCESS";
                if (isShown(d, errorBox)) return "ERROR";
                return null;
            });
        } catch (TimeoutException e) {
            return "NONE";
        }
    }
    public String getErrorText() {
        return driver.findElement(errorBox).getText();
    }

    private boolean isShown(WebDriver d, By by) {
        List<WebElement> elements = d.findElements(by);
        return !elements.isEmpty() && elements.get(0).isDisplayed();
    }
}