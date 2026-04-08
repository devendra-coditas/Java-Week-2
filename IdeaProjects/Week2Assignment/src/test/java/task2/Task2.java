package task2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class Task2 {

    public static void radioButtonAndCheckboxes(WebDriver driver){
        System.out.println("=== TASK 2   Radio Buttons & Checkboxes  ===");
        //1.  Navigate to the Register
        driver.findElement(By.linkText("My account")).click();
        driver.findElement(By.linkText("Register")).click();

        //2.Locate all radio buttons
        List<WebElement> radioButtons = driver.findElements(By.xpath("//input[@type='radio']"));
        System.out.println("Radio Button Count is "+radioButtons.size());

        //3.Locate the Newsletter 'Yes' radio button
        WebElement yesButton = driver.findElement(By.id("input-newsletter-yes"));

        //4.Click the Yes radio button — verify it is selected
        driver.findElement(By.xpath("//label[@for='input-newsletter-yes']")).click();
        if (yesButton.isSelected())
        {
            System.out.println("Passed: Option 'Yes' selected");
        }else {
            System.out.println("Failed: Option 'Yes' not selected");
        }

        //5. Locate the Newsletter 'No' radio button
        WebElement noButton = driver.findElement(By.id("input-newsletter-no"));

        //6.Click the no radio button — verify it is selected
        driver.findElement(By.xpath("//label[@for='input-newsletter-no']")).click();
        if (noButton.isSelected())
        {
            System.out.println("Passed: Option 'No' selected");
        }else {
            System.out.println("Failed: Option 'No' not selected");
        }
        //7. Verify Yes is now deselected: isSelected()
        if (!(yesButton.isSelected()))
        {
            System.out.println("Passed: Option 'Yes' Not selected");
        }else {
            System.out.println("Failed: Option 'Yes' selected");
        }
        //8. Locate the Privacy Policy checkbox— verify it is initially NOT checked using isSelected()
        WebElement privacyPolicy = driver.findElement(By.id("input-agree"));
        if (!(privacyPolicy.isSelected()))
        {
            System.out.println("Passed: Option 'privacyPolicy' Not selected");
        }else {
            System.out.println("Failed: Option 'privacyPolicy' selected");
        }

        //9. Click the Privacy Policy checkbox — verify isSelected()
        WebElement privacyPolicyCheck = driver.findElement(By.xpath("//label[@for='input-agree']"));
        privacyPolicyCheck.click();
        if (privacyPolicy.isSelected())
        {
            System.out.println("Passed: Option 'privacyPolicy' selected");
        }else {
            System.out.println("Failed: Option 'privacyPolicy' Not selected");
        }
        //10. Click it again to uncheck — verify isSelected() returns false
        privacyPolicyCheck.click();
        if (privacyPolicy.isSelected())
        {
            System.out.println("Failed: Option 'privacyPolicy' selected");
        }else {
            System.out.println("Passed: Option 'privacyPolicy' Not selected");
        }
        System.out.println("=== Task 2 Complete ====== Task 2 Complete — Radio buttons and checkboxes verified ===");
        System.out.println();
    }
}
