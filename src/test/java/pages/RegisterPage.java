package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {

    private WebDriver driver;

    private By registerButton = By.cssSelector("input[value='Register']");
    private By title = By.cssSelector("#rightPanel h1.title");

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    private void type(String fieldId, String value) {
        driver.findElement(By.id(fieldId)).clear();
        driver.findElement(By.id(fieldId)).sendKeys(value);
    }

    public void fillValidDetails(String username, String password) {
        type("customer.firstName", "Tanishka");
        type("customer.lastName", "Choudhary");
        type("customer.address.street", "12 Main Street");
        type("customer.address.city", "Delhi");
        type("customer.address.state", "Delhi");
        type("customer.address.zipCode", "110085");
        type("customer.phoneNumber", "9876543210");
        type("customer.ssn", "123-45-6789");
        type("customer.username", username);
        type("customer.password", password);
        type("repeatedPassword", password);
    }

    public void setField(String fieldId, String value) {
        type(fieldId, value);
    }

    public void clearField(String fieldId) {
        driver.findElement(By.id(fieldId)).clear();
    }

    public void submit() {
        driver.findElement(registerButton).click();
    }

    public String getTitle() {
        return driver.findElement(title).getText();
    }

    public String getFieldError(String fieldId) {
        return driver.findElement(By.id(fieldId + ".errors")).getText();
    }
}
