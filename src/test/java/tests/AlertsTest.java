package tests;

import pages.AlertsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AlertsTest extends BaseTest {

    @Test
    public void testJsAlert() {
        driver.get(BASE_URL + "/javascript_alerts");
        AlertsPage alertsPage = new AlertsPage(driver);

        alertsPage.clickJsAlert();
        String alertText = alertsPage.getAlertTextAndAccept();
        Assert.assertEquals(alertText, "I am a JS Alert");
        Assert.assertTrue(alertsPage.getResultText().contains("You successfully clicked an alert"));
    }

    @Test
    public void testJsConfirmCancel() {
        driver.get(BASE_URL + "/javascript_alerts");
        AlertsPage alertsPage = new AlertsPage(driver);

        alertsPage.clickJsConfirm();
        alertsPage.dismissAlert();
        Assert.assertTrue(alertsPage.getResultText().contains("You clicked: Cancel"));
    }

    @Test
    public void testJsPrompt() {
        driver.get(BASE_URL + "/javascript_alerts");
        AlertsPage alertsPage = new AlertsPage(driver);

        alertsPage.clickJsPrompt();
        alertsPage.sendTextToPrompt("Hello TestNG");
        Assert.assertTrue(alertsPage.getResultText().contains("You entered: Hello TestNG"));
    }
}
