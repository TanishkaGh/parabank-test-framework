package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class TransferFundsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By amountField = By.id("amount");
    private By fromAccount = By.id("fromAccountId");
    private By toAccount = By.id("toAccountId");
    private By transferButton = By.cssSelector("input[value='Transfer']");
    private By successBox = By.id("showResult");
    private By errorBox = By.id("showError");
    private By amountResult = By.id("amountResult");

    public TransferFundsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public int getAccountOptionCount() {
        wait.until(d -> new Select(d.findElement(fromAccount)).getOptions().size() >= 2);
        return new Select(driver.findElement(fromAccount)).getOptions().size();
    }

    public void transfer(String amount, int fromIndex, int toIndex) {
        wait.until(d -> new Select(d.findElement(fromAccount)).getOptions().size() >= 2
                && new Select(d.findElement(toAccount)).getOptions().size() >= 2);
        driver.findElement(amountField).clear();
        driver.findElement(amountField).sendKeys(amount);
        new Select(driver.findElement(fromAccount)).selectByIndex(fromIndex);
        new Select(driver.findElement(toAccount)).selectByIndex(toIndex);
        driver.findElement(transferButton).click();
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

    public String getAmountResult() {
        return driver.findElement(amountResult).getText();
    }

    private boolean isShown(WebDriver d, By by) {
        List<WebElement> elements = d.findElements(by);
        return !elements.isEmpty() && elements.get(0).isDisplayed();
    }
}