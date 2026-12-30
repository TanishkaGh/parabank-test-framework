package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test(groups = "smoke")
    public void validLoginShowsAccountsOverview() {
        String username = registerNewUser();
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.logout();
        loginPage.login(username, PASSWORD);
        Assert.assertEquals(loginPage.getTitle(), "Accounts Overview");
    }

    @Test(groups = "knownDefect", description = "BUG: invalid credentials are accepted")
    public void wrongPasswordShowsError() {
        String username = registerNewUser();
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.logout();
        loginPage.login(username, "WrongPass@1");
        Assert.assertEquals(loginPage.getErrorMessage(),
                "The username and password could not be verified.");
    }

    @Test(groups = "knownDefect", description = "BUG: invalid credentials are accepted")
    public void unknownUserShowsError() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("nouser" + System.currentTimeMillis(), "Whatever@1");
        Assert.assertEquals(loginPage.getErrorMessage(),
                "The username and password could not be verified.");
    }

    @Test
    public void emptyUsernameAndPasswordShowsError() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("", "");
        Assert.assertEquals(loginPage.getErrorMessage(), "Please enter a username and password.");
    }

    @Test
    public void emptyPasswordShowsError() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("someuser", "");
        Assert.assertEquals(loginPage.getErrorMessage(), "Please enter a username and password.");
    }

    @Test
    public void logoutReturnsToLoginForm() {
        registerNewUser();
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.logout();
        Assert.assertTrue(loginPage.isLoginFormShown());
    }
}