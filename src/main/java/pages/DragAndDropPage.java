package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropPage extends BasePage {

    @FindBy(id = "column-a")
    private WebElement columnA;

    @FindBy(id = "column-b")
    private WebElement columnB;

    @FindBy(css = "#column-a header")
    private WebElement columnAText;

    @FindBy(css = "#column-b header")
    private WebElement columnBText;

    public DragAndDropPage(WebDriver driver) {
        super(driver);
    }

    public void dragAToB() {
        Actions actions = new Actions(driver);
        actions.dragAndDrop(columnA, columnB).perform();
    }

    public String getColumnAText() {
        return columnAText.getText();
    }

    public String getColumnBText() {
        return columnBText.getText();
    }
}
