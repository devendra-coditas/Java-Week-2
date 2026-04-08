package task2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Runner {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        Task1.selectclass(driver);
        Task1.withoutSelectclass(driver);
        Task2.radioButtonAndCheckboxes(driver);
        Task3.Alerts(driver);
        Task4.frames(driver);
        Task5.FileHandling(driver);
        Task6.actionsClass(driver);
        Task7.javaScriptExecutor(driver);
        driver.quit();
    }

}
