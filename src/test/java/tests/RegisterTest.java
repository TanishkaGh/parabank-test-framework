package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.RegisterPage;

public class RegisterTest extends BaseTest {

    private RegisterPage openRegisterPage() {
        getDriver().get(BASE_URL + "register.htm");
        return new RegisterPage(getDriver());
    }

    @Test(groups = "smoke")
    public void validRegistrationShowsWelcome() {
        String username = registerNewUser();
        Assert.assertEquals(new RegisterPage(getDriver()).getTitle(), "Welcome " + username);
    }

    @DataProvider(name = "requiredFields")
    public Object[][] requiredFields() {
        return new Object[][] {
                {"customer.firstName", "First name is required."},
                {"customer.lastName", "Last name is required."},
                {"customer.address.street", "Address is required."},
                {"customer.address.city", "City is required."},
                {"customer.address.state", "State is required."},
                {"customer.address.zipCode", "Zip Code is required."},
                {"customer.ssn", "Social Security Number is required."},
                {"customer.username", "Username is required."},
                {"customer.password", "Password is required."},
                {"repeatedPassword", "Password confirmation is required."}
        };
    }

    @Test(dataProvider = "requiredFields")
    public void emptyRequiredFieldShowsError(String fieldId, String expectedError) {
        RegisterPage registerPage = openRegisterPage();
        registerPage.fillValidDetails(uniqueUsername(), PASSWORD);
        registerPage.clearField(fieldId);
        registerPage.submit();
        Assert.assertEquals(registerPage.getFieldError(fieldId), expectedError);
    }

    @Test
    public void mismatchedPasswordsShowError() {
        RegisterPage registerPage = openRegisterPage();
        registerPage.fillValidDetails(uniqueUsername(), PASSWORD);
        registerPage.setField("repeatedPassword", "Different@123");
        registerPage.submit();
        Assert.assertEquals(registerPage.getFieldError("repeatedPassword"), "Passwords did not match.");
    }

    @Test
    public void duplicateUsernameShowsError() {
        String username = registerNewUser();
        new pages.LoginPage(getDriver()).logout();

        RegisterPage registerPage = openRegisterPage();
        registerPage.fillValidDetails(username, PASSWORD);
        registerPage.submit();
        Assert.assertEquals(registerPage.getFieldError("customer.username"), "This username already exists.");
    }
}
