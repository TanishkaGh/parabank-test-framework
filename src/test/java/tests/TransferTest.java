package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.OpenAccountPage;
import pages.TransferFundsPage;

public class TransferTest extends BaseTest {

    private TransferFundsPage setupTwoAccountsAndOpenTransfer() {
        boolean isNewUser = loginSharedUser();
        if (isNewUser) {
            getDriver().get(BASE_URL + "openaccount.htm");
            OpenAccountPage openAccountPage = new OpenAccountPage(getDriver());
            openAccountPage.openAccount("SAVINGS");
            openAccountPage.getNewAccountId();
        }
        getDriver().get(BASE_URL + "transfer.htm");
        return new TransferFundsPage(getDriver());
    }

    @Test(groups = "smoke")
    public void validTransferSucceeds() {
        TransferFundsPage page = setupTwoAccountsAndOpenTransfer();
        page.transfer("100", 0, 1);
        Assert.assertEquals(page.getOutcome(), "SUCCESS");
    }

    @Test
    public void transferShowsCorrectAmount() {
        TransferFundsPage page = setupTwoAccountsAndOpenTransfer();
        page.transfer("100", 0, 1);
        page.getOutcome();
        Assert.assertEquals(page.getAmountResult(), "$100.00");
    }

    @Test
    public void decimalAmountTransferSucceeds() {
        TransferFundsPage page = setupTwoAccountsAndOpenTransfer();
        page.transfer("25.50", 0, 1);
        page.getOutcome();
        Assert.assertEquals(page.getAmountResult(), "$25.50");
    }

    @Test
    public void transferPageListsBothAccounts() {
        TransferFundsPage page = setupTwoAccountsAndOpenTransfer();
        Assert.assertEquals(page.getAccountOptionCount(), 2);
    }

    @Test
    public void emptyAmountIsRejected() {
        TransferFundsPage page = setupTwoAccountsAndOpenTransfer();
        page.transfer("", 0, 1);
        Assert.assertNotEquals(page.getOutcome(), "SUCCESS");
    }

    @Test
    public void lettersInAmountAreRejected() {
        TransferFundsPage page = setupTwoAccountsAndOpenTransfer();
        page.transfer("abc", 0, 1);
        Assert.assertNotEquals(page.getOutcome(), "SUCCESS");
    }

    @Test(groups = "knownDefect", description = "BUG: negative transfer amount is accepted")
    public void negativeAmountIsRejected() {
        TransferFundsPage page = setupTwoAccountsAndOpenTransfer();
        page.transfer("-50", 0, 1);
        Assert.assertNotEquals(page.getOutcome(), "SUCCESS");
    }

    @Test(groups = "knownDefect", description = "BUG: zero transfer amount is accepted")
    public void zeroAmountIsRejected() {
        TransferFundsPage page = setupTwoAccountsAndOpenTransfer();
        page.transfer("0", 0, 1);
        Assert.assertNotEquals(page.getOutcome(), "SUCCESS");
    }

    @Test(groups = "knownDefect", description = "BUG: transfer above account balance is accepted")
    public void transferMoreThanBalanceIsRejected() {
        TransferFundsPage page = setupTwoAccountsAndOpenTransfer();
        page.transfer("1000000", 0, 1);
        Assert.assertNotEquals(page.getOutcome(), "SUCCESS");
    }

    @Test(groups = "knownDefect", description = "BUG: transfer to the same account is accepted")
    public void transferToSameAccountIsRejected() {
        TransferFundsPage page = setupTwoAccountsAndOpenTransfer();
        page.transfer("50", 0, 0);
        Assert.assertNotEquals(page.getOutcome(), "SUCCESS");
    }
}