package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FileUploadPage extends BasePage {

    @FindBy(id = "file-upload")
    private WebElement fileInput;

    @FindBy(id = "file-submit")
    private WebElement submitButton;

    @FindBy(id = "uploaded-files")
    private WebElement uploadedFilesMessage;

    public FileUploadPage(WebDriver driver) {
        super(driver);
    }

    public void uploadFile(String absoluteFilePath) {
        fileInput.sendKeys(absoluteFilePath);
    }

    public void clickUpload() {
        submitButton.click();
    }

    public String getUploadedFileName() {
        return uploadedFilesMessage.getText();
    }
}
