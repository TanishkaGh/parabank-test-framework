package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {

    private WebDriver driver;

    private By usernameField = By.name("username");
    private By passwordField = By.name("password");
    private By loginButton = By.cssSelector("input[value='Log In']");
    private By errorMessage = By.cssSelector("#rightPanel p.error");
    private By logoutLink = By.linkText("Log Out");
    private By title = By.cssSelector("#rightPanel h1.title");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String username, String password) {
        driver.findElement(usernameField).sendKeys(username);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(loginButton).click();
    }

    public void logout() {
        driver.findElement(logoutLink).click();
    }

    public String getErrorMessage() {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(d -> {
                    for (WebElement element : d.findElements(errorMessage)) {
                        String text = element.getText().trim();
                        if (!text.isEmpty()) {
                            return text;
                        }
                    }
                    return null;
                });
    }

    public String getTitle() {
        return driver.findElement(title).getText();
    }

    public boolean isLoginFormShown() {
        return !driver.findElements(loginButton).isEmpty();
    }
}
