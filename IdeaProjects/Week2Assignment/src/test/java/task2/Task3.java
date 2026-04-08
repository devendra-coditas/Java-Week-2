package task2;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Task3 {
    public static void Alerts(WebDriver driver){
        System.out.println("=== TASK 3   Alerts — Simple, Confirm, Prompt ===");
        //1.  Navigate to herokuapp.com
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");

        //2. Verify the page title contains 'The Internet'
        String expectedTitle="The Internet";
        if (driver.getTitle().contains(expectedTitle)) {
            System.out.println("Passed: Title Contains 'The Internet'");
        }else {
            System.out.println("Failed: Title Not Contains 'The Internet'");
        }

        //3.  Locate 'Click for JS Alert' button and click it
        driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
        //4. Switch to the alert
        Alert alt= driver.switchTo().alert();
        //5. Print the alert text
        System.out.println("Alert Text is: "+alt.getText());
        //6.Accept it
        alt.accept();
        //7.Verify the result message on the page 'You successfully clicked an alert'
        String expectedText="You successfully clicked an alert";
        String actualText=driver.findElement(By.id("result")).getText();
        if (expectedText.contains(actualText)) {
            System.out.println("Passed: The Result Text Contains: " + actualText);
        }else {
            System.out.println("Failed: The Result Text Contains: " + actualText);
        }
        //8.Locate 'Click for JS Confirm' button and click it
        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
        //9.Switch to alert — print alert text — DISMISS it
        Alert confirmAlt= driver.switchTo().alert();
        System.out.println("Confirm Alert Text is: "+confirmAlt.getText());
        confirmAlt.dismiss();
        //10. Verify it contains 'You clicked: Cancel' — print PASS/FAIL
        String confirmAltExpectedText="You clicked: Cancel";
        String confirmAltActualText=driver.findElement(By.id("result")).getText();
        if (confirmAltExpectedText.contains(confirmAltActualText)) {
            System.out.println("Passed: The Confirm Alert Result Text Contains: " + confirmAltActualText);
        }else {
            System.out.println("Failed: The Confirm Alert Result Text Contains: " + confirmAltActualText);
        }
        //11.  Locate 'Click for JS Prompt' button
        driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
        //12. Switch to alert — type 'LambdaTest SDET'  — accept it
        Alert promptAlt= driver.switchTo().alert();
        promptAlt.sendKeys("LambdaTest SDET");
        promptAlt.accept();
        //13.Verify it contains 'You entered: LambdaTest SDET' — print PASS/FAIL
        String promptAltExpectedText="You entered: LambdaTest SDET";
        String promptAltActualText=driver.findElement(By.id("result")).getText();
        if (promptAltExpectedText.contains(promptAltActualText)) {
            System.out.println("Passed: The Prompt Alert Result Text Contains: " + promptAltActualText);
        }else {
            System.out.println("Failed: The Prompt Alert Result Text contains: " + promptAltActualText);
        }
        System.out.println("=== Task 3 Complete — All 3 alert types handled ===");
        System.out.println();
    }
}
