package tests;

import io.restassured.RestAssured;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AccountsOverviewPage;

public class ApiBalanceTest extends BaseTest {

    @Test
    public void uiBalanceMatchesApiBalance() {
        registerNewUser();
        getDriver().get(BASE_URL + "overview.htm");

        AccountsOverviewPage overview = new AccountsOverviewPage(getDriver());
        String accountId = overview.getAccountNumbers().get(0);

        String uiBalance = getDriver().findElement(
                By.xpath("//table[@id='accountTable']/tbody/tr[1]/td[2]")).getText();

        double apiBalance = RestAssured.given()
                .accept("application/json")
                .when()
                .get(BASE_URL + "services/bank/accounts/" + accountId)
                .then()
                .statusCode(200)
                .extract().jsonPath().getDouble("balance");

        Assert.assertEquals(uiBalance, String.format("$%.2f", apiBalance));
    }
}