package task2;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class Task7 {
    public static void javaScriptExecutor(WebDriver driver)
    {
        System.out.println("=== Task7 JavaScriptExecutor — Scroll, Click, Value, Highlight  ===");

        //PART A
        //1.Scroll: Navigate to HOME
        driver.get("https://ecommerce-playground.lambdatest.io/");
        driver.findElement(By.xpath("//span[contains(text(),'Home')]")).click();

        //2. Scroll to bottom
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement footer = driver.findElement(By.className("footer"));
        js.executeScript("arguments[0].scrollIntoView(true);",footer);

        //3. Locate the footer element verify isDisplayed()
        if (footer.isDisplayed()){
            System.out.println("Passed: Scroll to footer");
        }else {
            System.out.println("Failed: Doesn't Scroll to footer");
        }

        //4. Scroll back to top
        js.executeScript("window.scrollTo(0,0);");

        //5.Locate the 'Top Trending Categories' heading scroll to it
        WebElement trendingCategories = driver.findElement(By.id("entry_218389"));
        js.executeScript("arguments[0].scrollIntoView(true);",trendingCategories);
        System.out.println("Trending Text: "+trendingCategories.getText());

        // PART B
        //6.JSE Click: Navigate to https://the-internet.herokuapp.com/add_remove_elements/
        driver.get("https://the-internet.herokuapp.com/add_remove_elements/");

        //7.  Locate 'Add Element'
        WebElement addElement = driver.findElement(By.xpath("//button[@onclick='addElement()']"));

        //8.  Click it 3 times using a loop
        for (int i=0; i<3;i++)
        {
            js.executeScript("arguments[0].click();",addElement);
        }

        //9.  Count Delete buttons— verify count is 3
        List<WebElement> deleteElements = driver.findElements(By.xpath("//button[@onclick='deleteElement()']"));
        if (deleteElements.size()==3)
        {
            System.out.println("Passed: Button Clicked For 3 Times");
        }else {
            System.out.println("Failed: Button Didn't Clicked For 3 Times");
        }

        // PART C
        //10.Set Value + Highlight: Navigate to Register page
        driver.get("https://ecommerce-playground.lambdatest.io/index.php?route=account/register");

        //11.Locate First Name input using By.name('firstname')
        WebElement firstName = driver.findElement(By.name("firstname"));

        //12.Highlight it
        js.executeScript("arguments[0].setAttribute('style','border:3px solid red; background:#FFFDE7;');", firstName);

        //13.Set value via JSE
        String value="SDET Automation";
        js.executeScript("arguments[0].value='SDET Automation';",firstName);

        //14.Read it back
        String inputValue = (String) js.executeScript("return arguments[0].value;", firstName);
        if (inputValue.equals(value))
        {
            System.out.println("Passed: First Name Filled Text Matched "+inputValue);
        }else {
            System.out.println("Failed: First Name Filled Text Doesn't Matched "+inputValue);
        }

        //15. Remove highlight
        js.executeScript("arguments[0].setAttribute('style','');", firstName);

        //16.  Check readyState
        String state = (String) js.executeScript("return document.readyState;");
        String expectedState="complete";
        if (state.equals(expectedState))
        {
            System.out.println("Passed: State Matched ");
        }else {
            System.out.println("Failed: State Doesn't Matched ");
        }

        System.out.println("=== Task 7 Complete — JSE scroll, click, value, highlight, readyState verified ===");
        System.out.println();

    }
}
