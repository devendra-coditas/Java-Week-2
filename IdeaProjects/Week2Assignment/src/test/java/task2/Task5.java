package task2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import java.util.List;

public class Task5 {
    public static void  FileHandling(WebDriver driver)
    {
        System.out.println("=== TASK 5 File Upload & File Download  ===");
        //PART A
        //1.Simple Upload
        driver.navigate().to(" https://the-internet.herokuapp.com/upload");

        //2.  Upload file
        WebElement fileUpload = driver.findElement(By.id("file-upload"));
        fileUpload.sendKeys("C:\\Users\\Coditas-Admin\\IdeaProjects\\org.selenium\\src\\test\\java\\Task2\\testfile.txt");

        //3.Verify file name appears in input
        String fileName =fileUpload.getText();
        String expectedFileName="testfile.txt";
        if (fileName.equals(expectedFileName))
        {
            System.out.println("Passed: File name Matched");
        }
        else {
            System.out.println("Failed: File name doesn't Matched");
        }

        //4.  Click the Upload button
        WebElement fileUploadButton = driver.findElement(By.id("file-submit"));
        fileUploadButton.click();

        //5.  Verify success equals 'testfile.txt'
        String resultFile=driver.findElement(By.id("uploaded-files")).getText();
        if(resultFile.equals(expectedFileName))
        {
            System.out.println("Passed: Uploaded File name Matched");
        }else {
            System.out.println("Failed: Uploaded File name doesn't Matched");
        }

        // PART B
        //6.File Download: Navigate to https://the-internet.herokuapp.com/download
        driver.navigate().to("https://the-internet.herokuapp.com/download");

        // 7. Get all download links
        List<WebElement> links = driver.findElements(By.cssSelector("div.example a"));
        System.out.println("Download links count: " + links.size());

        // 8. Click the first link to start the download
        if (!links.isEmpty()) {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement firstLink = wait.until(ExpectedConditions.elementToBeClickable(links.get(0)));
            System.out.println("Clicking: " + firstLink.getText());
            firstLink.click();
        }

        // 9. Poll every 1 second up to 20 seconds: check if a non-.crdownload file exists
        String downloadPath = "C:\\Users\\Coditas-Admin\\Downloads"; // adjust to your DL_PATH
        File downloadDir = new File(downloadPath);
        File downloadedFile = null;

        for (int i = 0; i < 20; i++) {
            File[] files = downloadDir.listFiles();
            if (files != null) {
                for (File f : files) {
                    if (!f.getName().endsWith(".crdownload")) {
                        downloadedFile = f;
                        break;
                    }
                }
            }
            if (downloadedFile != null) break;
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // 10. Once found: print the file name and its size in bytes — print PASS/FAIL
        if (downloadedFile != null) {
            System.out.println("Downloaded File: " + downloadedFile.getName());
            System.out.println("Size (bytes): " + downloadedFile.length());
            System.out.println("PASS: File downloaded successfully");
        } else {
            System.out.println("FAIL: File not downloaded within timeout");
        }

        System.out.println("=== Task 5 Complete — File upload and download verified ===");
        System.out.println();



    }

}
