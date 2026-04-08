package task2;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class Task6 {
    public static void actionsClass(WebDriver driver) {
        System.out.println("=== TASK 6 Actions Class — Hover, Keyboard, Drag & Drop ===");
        //1.PART A — Mega Menu Hover: Navigate to HOME
        driver.get("https://ecommerce-playground.lambdatest.io/");
        driver.findElement(By.xpath("//span[contains(text(),'Home')]")).click();

        //2.  Create Actions object
        Actions actions = new Actions(driver);

        //3.  Locate the 'Mega Menu' navbar link
        WebElement megaMenu = driver.findElement(By.xpath("//span[contains(text(),'Mega Menu')]"));
        actions.moveToElement(megaMenu).perform();

        //4.locate the 'Apple' link under Mobiles section
        String actualMenuText = driver.findElement(By.xpath("//a[@title='Apple']")).getText();
        String expectedMenuText = "Apple";

        //5.Print the link text to confirm submenu is visible
        if (actualMenuText.equals(expectedMenuText)) {
            System.out.println("Passed: The Submenu Text is Matched with " + actualMenuText);
        } else {
            System.out.println("Failed: The Submenu Text doesn't Matched with " + actualMenuText);
        }

        // PART B
        //7.Keyboard Actions: Navigate to https://the-internet.herokuapp.com/key_presses
        driver.get("https://the-internet.herokuapp.com/key_presses");

        //8.Locate the input field using By.id('target')
        WebElement inputField = driver.findElement(By.id("target"));
        inputField.click();
        //9.  Click the field then send ENTER key
        actions.keyDown(Keys.ENTER).perform();
        actions.keyDown(Keys.ENTER).perform();

        //10.  Print By.id('result').getText()
        WebElement result = driver.findElement(By.id("result"));
        System.out.println("Result Text is : " + result.getText());

        //11.  Send TAB key — print the result
        actions.keyDown(Keys.TAB).perform();
        System.out.println("Result Text is : " + result.getText());

        //12.  Perform Ctrl+A:
        actions.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
        System.out.println("Result Text is : " + result.getText());

        //PART C
        //13Drag & Drop: Navigate to https://the-internet.herokuapp.com/drag_and_drop
        driver.get("https://the-internet.herokuapp.com/drag_and_drop");

        //14.  Locate column A and column B
        WebElement elementA = driver.findElement(By.id("column-a"));
        WebElement elementB = driver.findElement(By.id("column-b"));

        //15.  Print text of A and B before drag — should be 'A' and 'B'
        System.out.println("Text Before Drag: ");
        System.out.println("Text of Element A is: " + elementA.getText());
        System.out.println("Text of Element B is: " + elementB.getText());

        //16.Drag A onto B
        actions.dragAndDrop(elementA, elementB).perform();
        String elementAText = elementA.getText();
        String elementBText = elementB.getText();
        //17.  Print text of A and B after drag — verify they swapped to 'B' and 'A' — print PASS/FAIL
        System.out.println("Text Before Drag: ");
        System.out.println("Text of Element A is: " + elementAText);
        System.out.println("Text of Element B is: " + elementBText);

        if (elementAText.equals("B") && elementBText.equals("A")) {
            System.out.println("Passed: Elements are Swaaped ");
        } else {
            System.out.println("Failed: Elements are not Swaaped ");
        }

        System.out.println("=== Task 6 Complete — Hover, Keyboard, Drag and Drop verified ===");
        System.out.println();


    }
}
