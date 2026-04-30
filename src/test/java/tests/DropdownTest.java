package tests;

import pages.DropdownPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DropdownTest extends BaseTest {

    @Test
    public void testSelectByValue() {
        driver.get(BASE_URL + "/dropdown");
        DropdownPage dropdownPage = new DropdownPage(driver);

        dropdownPage.selectByValue("2");
        Assert.assertEquals(dropdownPage.getSelectedOptionText(), "Option 2");
    }
}
