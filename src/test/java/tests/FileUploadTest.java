package tests;

import pages.FileUploadPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.io.File;

public class FileUploadTest extends BaseTest {

    @Test
    public void testFileUpload() {
        driver.get(BASE_URL + "/upload");
        FileUploadPage uploadPage = new FileUploadPage(driver);

        String filePath = System.getProperty("user.dir") + File.separator + "testfile.txt";
        uploadPage.uploadFile(filePath);
        uploadPage.clickUpload();

        Assert.assertTrue(uploadPage.getUploadedFileName().contains("testfile.txt"));
    }
}
