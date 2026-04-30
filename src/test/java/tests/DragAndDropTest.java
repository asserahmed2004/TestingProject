package tests;

import pages.DragAndDropPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DragAndDropTest extends BaseTest {

    @Test
    public void testDragAndDrop() {
        driver.get(BASE_URL + "/drag_and_drop");
        DragAndDropPage dragPage = new DragAndDropPage(driver);

        String beforeA = dragPage.getColumnAText();
        String beforeB = dragPage.getColumnBText();

        dragPage.dragAToB();

        Assert.assertEquals(dragPage.getColumnAText(), beforeB);
        Assert.assertEquals(dragPage.getColumnBText(), beforeA);
    }
}
