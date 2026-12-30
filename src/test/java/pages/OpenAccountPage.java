package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OpenAccountPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By accountType = By.id("type");
    private By fromAccount = By.id("fromAccountId");
    private By openButton = By.cssSelector("input[value='Open New Account']");
    private By resultTitle = By.cssSelector("#openAccountResult h1.title");
    private By newAccountId = By.id("newAccountId");

    public OpenAccountPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void openAccount(String type) {
        new Select(driver.findElement(accountType)).selectByVisibleText(type);
        wait.until(d -> new Select(d.findElement(fromAccount)).getOptions().size() > 0);
        driver.findElement(openButton).click();
    }

    public String getResultTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(resultTitle)).getText();
    }

    public String getNewAccountId() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(newAccountId)).getText();
    }
}