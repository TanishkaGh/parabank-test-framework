package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class AccountsOverviewPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By accountLinks = By.cssSelector("#accountTable tbody tr td a");
    private By accountTable = By.id("accountTable");
    private By title = By.cssSelector("#rightPanel h1.title");

    public AccountsOverviewPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    private List<WebElement> waitForAccounts() {
        return wait.until(d -> {
            List<WebElement> links = d.findElements(accountLinks);
            return links.isEmpty() ? null : links;
        });
    }

    public int getAccountCount() {
        return waitForAccounts().size();
    }

    public List<String> getAccountNumbers() {
        List<String> numbers = new ArrayList<>();
        for (WebElement link : waitForAccounts()) {
            numbers.add(link.getText());
        }
        return numbers;
    }

    public String getTableText() {
        waitForAccounts();
        return driver.findElement(accountTable).getText();
    }

    public void openFirstAccount() {
        waitForAccounts().get(0).click();
    }

    public String getTitle() {
        return driver.findElement(title).getText();
    }
}