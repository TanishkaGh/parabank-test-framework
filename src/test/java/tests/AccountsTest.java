package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AccountsOverviewPage;
import pages.OpenAccountPage;

public class AccountsTest extends BaseTest {

    private AccountsOverviewPage openOverview() {
        getDriver().get(BASE_URL + "overview.htm");
        return new AccountsOverviewPage(getDriver());
    }

    private OpenAccountPage openNewAccountPage() {
        getDriver().get(BASE_URL + "openaccount.htm");
        return new OpenAccountPage(getDriver());
    }

    @Test
    public void newUserHasOneAccount() {
        registerNewUser();
        Assert.assertEquals(openOverview().getAccountCount(), 1);
    }

    @Test
    public void overviewShowsTotalRow() {
        registerNewUser();
        Assert.assertTrue(openOverview().getTableText().contains("Total"));
    }

    @Test(groups = "smoke")
    public void openCheckingAccountSucceeds() {
        registerNewUser();
        OpenAccountPage openAccountPage = openNewAccountPage();
        openAccountPage.openAccount("CHECKING");
        Assert.assertEquals(openAccountPage.getResultTitle(), "Account Opened!");
    }

    @Test
    public void openSavingsAccountSucceeds() {
        registerNewUser();
        OpenAccountPage openAccountPage = openNewAccountPage();
        openAccountPage.openAccount("SAVINGS");
        Assert.assertEquals(openAccountPage.getResultTitle(), "Account Opened!");
    }

    @Test
    public void newAccountNumberIsShown() {
        registerNewUser();
        OpenAccountPage openAccountPage = openNewAccountPage();
        openAccountPage.openAccount("CHECKING");
        Assert.assertTrue(openAccountPage.getNewAccountId().matches("\\d+"));
    }

    @Test
    public void newAccountAppearsInOverview() {
        registerNewUser();
        OpenAccountPage openAccountPage = openNewAccountPage();
        openAccountPage.openAccount("SAVINGS");
        String newId = openAccountPage.getNewAccountId();

        AccountsOverviewPage overview = openOverview();
        Assert.assertEquals(overview.getAccountCount(), 2);
        Assert.assertTrue(overview.getAccountNumbers().contains(newId));
    }

    @Test
    public void accountLinkOpensDetails() {
        registerNewUser();
        AccountsOverviewPage overview = openOverview();
        overview.openFirstAccount();
        Assert.assertEquals(overview.getTitle(), "Account Details");
    }
}