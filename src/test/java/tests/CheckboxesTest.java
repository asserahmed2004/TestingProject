package tests;

import pages.CheckboxesPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckboxesTest extends BaseTest {

    @Test
    public void testCheckAndUncheck() {
        driver.get(BASE_URL + "/checkboxes");
        CheckboxesPage checkboxesPage = new CheckboxesPage(driver);

        checkboxesPage.deselectCheckbox(1);
        Assert.assertFalse(checkboxesPage.isCheckboxSelected(1));

        checkboxesPage.selectCheckbox(0);
        Assert.assertTrue(checkboxesPage.isCheckboxSelected(0));
    }
}
