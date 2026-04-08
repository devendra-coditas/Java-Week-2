package task2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class Task4 {

    public static void frames(WebDriver driver) throws InterruptedException {
        System.out.println("=== TASK 4 Frames & iFrames ===");
        //  PART A
        // 1.Frames: Navigate to https://the-internet.herokuapp.com/frames
        driver.get("https://the-internet.herokuapp.com/frames");

        //2.Switch into the LEFT frame
        driver.findElement(By.linkText("Nested Frames")).click();
        driver.switchTo().frame("frame-top");
        driver.switchTo().frame("frame-left");

        //3. Read the text insideprint it
        String leftFrameText=driver.findElement(By.tagName("body")).getText();
        System.out.println("Left Frame Text is: "+leftFrameText);

        //4.Switch back to main page
        driver.switchTo().parentFrame();

        //5. Switch into the RIGHT frame read and print its body text
//        driver.switchTo().frame("frame-top");
        driver.switchTo().frame("frame-right");
        String rightFrameText=driver.findElement(By.tagName("body")).getText();
        System.out.println("Right Frame Text is: "+rightFrameText);

        //6.PART B
        //7. Nested Frames
        driver.switchTo().parentFrame();

        //8.  Switch to the TOP frame
//        driver.switchTo().frame("frame-top");

        //9.  From inside frame-top, switch to MIDDLE
        driver.switchTo().frame("frame-middle");

        //10.Read the body text — verify it equals 'MIDDLE' — print PASS/FAIL
        String expectedMiddleFrameText="MIDDLE";
        String actualMiddleFrameText= driver.findElement(By.tagName("body")).getText();
        if (expectedMiddleFrameText.equals(actualMiddleFrameText))
        {
            System.out.println("Passed: The Middle Frame text is: "+actualMiddleFrameText);
        } else {
            System.out.println("Failed: The Middle Frame text is: "+actualMiddleFrameText);
        }

        //PART C
        //11.iFrame: https://www.globalsqa.com/demo-site/frames-and-windows/#iFrame
        driver.navigate().to("https://www.globalsqa.com/demo-site/frames-and-windows/#iFrame");

        //12. Switch into the iframe
        driver.switchTo().frame("globalSqa");

        //13.Locate Search field  and search the text :- Selenium
        driver.findElement(By.id("s")).sendKeys("Selenium");
        driver.findElement(By.className("button_search")).click();

        //14.Count the search result
        List<WebElement> searchList = driver.findElements(By.cssSelector(".search_res li"));
        System.out.println("Search Result Count is: "+searchList.size());

        //15.verify  the search  result contain search text - Print PASS/FAIL
//        System.out.println(driver.findElement(By.cssSelector(".page_heading h1")).getText());
        Thread.sleep(4000);
        String resultText = driver.findElement(By.cssSelector(".page_heading h1")).getText();
        String expectedText="Selenium";

        if (resultText.contains(expectedText))
        {
            System.out.println("Passed: Search Result Contains: "+expectedText);
        }else {
            System.out.println("Failed: Search Result Not Contains: " + expectedText);
        }

        System.out.println("=== Task 4 Complete — Frames, Nested Frames, iFrame all done ===");
        System.out.println();


    }

}
