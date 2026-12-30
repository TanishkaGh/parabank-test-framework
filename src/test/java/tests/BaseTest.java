package tests;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.RegisterPage;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BaseTest {

    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    protected static final String BASE_URL = "https://parabank.parasoft.com/parabank/";
    protected static final String PASSWORD = "Test@123";

    protected WebDriver getDriver() {
        return driver.get();
    }

    @BeforeMethod(alwaysRun = true)
    public void setup() {
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);

        if (System.getenv("CI") != null) {
            options.addArguments("--headless=new", "--no-sandbox",
                    "--disable-dev-shm-usage", "--window-size=1920,1080");
        }

        driver.set(new ChromeDriver(options));
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        getDriver().get(BASE_URL + "index.htm");
    }


    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE && getDriver() != null) {
            try {
                File src = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.FILE);
                File dest = new File("screenshots/" + result.getName() + ".png");
                dest.getParentFile().mkdirs();
                Files.copy(src.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
            } catch (Exception e) {
                System.out.println("Screenshot failed: " + e.getMessage());
            }
        }
        if (getDriver() != null) {
            getDriver().quit();
            driver.remove();
        }
    }

    protected String uniqueUsername() {
        return "tanu" + System.currentTimeMillis() + Thread.currentThread().getId();
    }


    protected String registerNewUser() {
        String username = uniqueUsername();
        getDriver().get(BASE_URL + "register.htm");
        RegisterPage registerPage = new RegisterPage(getDriver());
        registerPage.fillValidDetails(username, PASSWORD);
        registerPage.submit();

        new WebDriverWait(getDriver(), Duration.ofSeconds(15))
                .until(ExpectedConditions.textToBePresentInElementLocated(
                        By.cssSelector("#rightPanel h1.title"), "Welcome"));
        return username;
    }

    private String sharedUser;

    protected boolean loginSharedUser() {
        if (sharedUser == null) {
            sharedUser = registerNewUser();
            return true;
        }
        getDriver().get(BASE_URL + "index.htm");
        getDriver().findElement(By.name("username")).sendKeys(sharedUser);
        getDriver().findElement(By.name("password")).sendKeys(PASSWORD);
        getDriver().findElement(By.cssSelector("input[value='Log In']")).click();
        new WebDriverWait(getDriver(), Duration.ofSeconds(15))
                .until(ExpectedConditions.urlContains("overview.htm"));
        return false;
    }
}
