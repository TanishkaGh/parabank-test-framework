package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.BillPayPage;

public class BillPayTest extends BaseTest {

    private BillPayPage openBillPay() {
        loginSharedUser();
        getDriver().get(BASE_URL + "billpay.htm");
        return new BillPayPage(getDriver());
    }

    @Test(groups = "smoke")
    public void validBillPaySucceeds() {
        BillPayPage page = openBillPay();
        page.fillValidDetails();
        page.send();
        Assert.assertEquals(page.getOutcome(), "SUCCESS");
    }

    @DataProvider(name = "requiredFields")
    public Object[][] requiredFields() {
        return new Object[][] {
                {"payee.name"},
                {"payee.address.street"},
                {"payee.address.city"},
                {"payee.address.state"},
                {"payee.address.zipCode"},
                {"payee.phoneNumber"},
                {"payee.accountNumber"},
                {"verifyAccount"},
                {"amount"}
        };
    }

    @Test(dataProvider = "requiredFields")
    public void emptyRequiredFieldIsRejected(String fieldName) {
        BillPayPage page = openBillPay();
        page.fillValidDetails();
        page.clearField(fieldName);
        page.send();
        Assert.assertNotEquals(page.getOutcome(), "SUCCESS");
    }

    @Test
    public void mismatchedAccountNumbersAreRejected() {
        BillPayPage page = openBillPay();
        page.fillValidDetails();
        page.setField("verifyAccount", "99999");
        page.send();
        Assert.assertNotEquals(page.getOutcome(), "SUCCESS");
    }

    @Test(groups = "knownDefect", description = "BUG: negative bill payment amount is accepted")
    public void negativeAmountIsRejected() {
        BillPayPage page = openBillPay();
        page.fillValidDetails();
        page.setField("amount", "-50");
        page.send();
        Assert.assertNotEquals(page.getOutcome(), "SUCCESS");
    }

    @Test
    public void lettersInAmountAreRejected() {
        BillPayPage page = openBillPay();
        page.fillValidDetails();
        page.setField("amount", "abc");
        page.send();
        Assert.assertNotEquals(page.getOutcome(), "SUCCESS");
    }
}