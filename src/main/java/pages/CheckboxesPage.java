package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

public class CheckboxesPage extends BasePage {

    @FindBy(css = "input[type='checkbox']")
    private List<WebElement> checkboxes;

    public CheckboxesPage(WebDriver driver) {
        super(driver);
    }

    public void selectCheckbox(int index) {
        WebElement cb = checkboxes.get(index);
        if (!cb.isSelected()) {
            cb.click();
        }
    }

    public void deselectCheckbox(int index) {
        WebElement cb = checkboxes.get(index);
        if (cb.isSelected()) {
            cb.click();
        }
    }

    public boolean isCheckboxSelected(int index) {
        return checkboxes.get(index).isSelected();
    }
}
