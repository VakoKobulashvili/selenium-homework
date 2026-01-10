package tests;

import base.BaseTest;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AlertsPage;

@Epic("Alerts")
@Feature("Textbox Alert")
public class AlertTests extends BaseTest {

    @Test(description = "Verify alert textbox input")
    @Story("User enters name in alert textbox")
    @Severity(SeverityLevel.CRITICAL)
    public void alertWithTextboxTest() {

        AlertsPage alertsPage = new AlertsPage(driver);
        alertsPage.open();

        String name = "Vako Kobulashvili";
        alertsPage.openTextboxAlert();
        alertsPage.enterNameAndAccept(name);

        Assert.assertTrue(alertsPage.getResultText().contains(name));
    }
}
