package task2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class Task1 {

    public static void selectclass(WebDriver driver) throws InterruptedException {
        System.out.println("=== Task 1  Dropdown — Select Class (Show & Sort By)  ===");
        driver.get("https://ecommerce-playground.lambdatest.io/");
        //1.  Navigate to the Cameras category page
        driver.findElement(By.id("entry_217832")).click();
        driver.findElement(By.xpath("//span[contains(text(),'Cameras')]")).click();

        //2. Title check
        System.out.println("--- Page Title Check ---");
        if (driver.getTitle().equals("Cameras")) {
            System.out.println("Test Case Passed: Title matched");
        } else {
            System.out.println("Test Case Failed: Title not matched");
        }

        WebElement dropDown = driver.findElement(By.xpath("//select[contains(@id,'input-limit-21240')]"));
        //3. instantiate the Select class
        Select sel = new Select(dropDown);

        //4. Dropdown options
        int count = 0;
        for (WebElement option : sel.getOptions()) {
            System.out.println("• " + option.getText());
            count++;
        }

        //5. Option count
        if (count == 5) {
            System.out.println("Passed: All options has been located");
        } else {
            System.out.println("Failed: All options has not been located");
        }

        //6. Select "25"
        sel.selectByVisibleText("25");
        WebElement dropDown1 = driver.findElement(By.className("custom-select"));
        Select sel1 = new Select(dropDown1);
        if (sel1.getFirstSelectedOption().getText().equals("25")) {
            System.out.println("Passed: Option '25' selected");
        } else {
            System.out.println("Failed: Option '25' not selected");
        }

        //7. Select "50"
        sel1.selectByValue("https://ecommerce-playground.lambdatest.io/index.php?route=product/category&path=33&limit=50");
        WebElement dropDown2 = driver.findElement(By.className("custom-select"));
        Select sel2 = new Select(dropDown2);
        if (sel2.getFirstSelectedOption().getText().equals("50")) {
            System.out.println("Passed: Option '50' selected");
        } else {
            System.out.println("Failed: Option '50' not selected");
        }

        //8.Select '15' using selectByIndex(0)
        sel2.selectByIndex(0);
        WebElement dropDown3 = driver.findElement(By.className("custom-select"));
        Select sel3 = new Select(dropDown3);
        if (sel3.getFirstSelectedOption().getText().equals("15")) {
            System.out.println("Passed: Option '15' selected");
        } else {
            System.out.println("Failed: Option '15' not selected");
        }

        //9. Now locate the 'Sort By'
        WebElement sortDropdown = driver.findElement(By.cssSelector("#input-sort-212403"));
        Select sortSelect = new Select(sortDropdown);

        //10.Sort By options
        System.out.println("Sort Options:  ");
        for (var ele : sortSelect.getOptions()) {
            System.out.println("• " + ele.getText());
        }
        //11. Select 'Name (A - Z)'
        sortSelect.selectByVisibleText("Name (A - Z)");
        WebElement sortDropdown1 = driver.findElement(By.cssSelector("#input-sort-212403"));
        Select sortSelect1 = new Select(sortDropdown1);
        if (sortSelect1.getFirstSelectedOption().getText().equals("Name (A - Z)")) {
            System.out.println("Passed: Option 'Name (A - Z)' selected");
        } else {
            System.out.println("Failed: Option 'Name (A - Z)' not selected");
        }

        //12. Select 'Name (A - Z)'
        sortSelect1.selectByVisibleText("Price (Low > High)");
        WebElement sortDropdown2 = driver.findElement(By.cssSelector("#input-sort-212403"));
        Select sortSelect2 = new Select(sortDropdown2);
        if (sortSelect2.getFirstSelectedOption().getText().equals("Price (Low > High)")) {
            System.out.println("Passed: Option 'Price (Low > High)' selected");
        } else {
            System.out.println("Failed: Option 'Price (Low > High)' not selected");
        }
        System.out.println("=== Task 1 Complete — Select class verified on Show and Sort By dropdowns ===");
        System.out.println();

    }

    public static void withoutSelectclass(WebDriver driver) {
        System.out.println("=== Task 1 Without Select Class ===");
        driver.get("https://ecommerce-playground.lambdatest.io/");
        //1.  Navigate to the Cameras category page
        driver.findElement(By.id("entry_217832")).click();
        driver.findElement(By.xpath("//span[contains(text(),'Cameras')]")).click();

        //2. Title check
        System.out.println("--- Page Title Check ---");
        if (driver.getTitle().equals("Cameras")) {
            System.out.println("Test Case Passed: Title matched");
        } else {
            System.out.println("Test Case Failed: Title not matched");
        }

        //3. Locate the 'Show' dropdown
        WebElement dropDown = driver.findElement(By.id("input-limit-212402"));

        //4.  Print all available options
        List<WebElement> dropDownOptions = driver.findElements(By.cssSelector("#input-limit-212402 option"));
        System.out.println("DropDown Options: ");
        for (var val : dropDownOptions) {
            System.out.println("• " + val.getText());
        }

        //5. Verify the option count is 5
        if (dropDownOptions.size() == 5) {
            System.out.println("Passed: All options has been located");
        } else {
            System.out.println("Failed: All options has not been located");
        }

        //6.Select '25' verify print PASS/FAIL
        driver.findElement(By.xpath("//option[text()='25']")).click();
        String option25 = driver.findElement(By.xpath("//option[text()='25']")).getAttribute("selected");
        String atr = "true";
        if (option25.equals(atr)) {
            System.out.println("Passed: Option '25' selected");
        } else {
            System.out.println("Failed: Option '25' not selected");
        }

        //7.Select '50' verify print PASS/FAIL
        driver.findElement(By.xpath("//option[text()='50']")).click();

        String option50 = driver.findElement(By.xpath("//select[@id='input-limit-212402']/option[text()='50']")).getAttribute("selected");

        if (option50.equals(atr)) {
            System.out.println("Passed: Option '50' selected");
        } else {
            System.out.println("Failed: Option '50' not selected");
        }

        //8.Select '15' verify print PASS/FAIL
        driver.findElement(By.xpath("//option[text()='15']")).click();

        String option15 = driver.findElement(By.xpath("//option[text()='15']")).getAttribute("selected");

        if (option15.equals(atr)) {
            System.out.println("Passed: Option '15' selected");
        } else {
            System.out.println("Failed: Option '15' not selected");
        }
        //9. Now locate the 'Sort By'
        driver.findElement(By.xpath("//option[text()='Name (A - Z)']")).click();

        //10.  Print all Sort By options
       List<WebElement> sortOptions=driver.findElements(By.cssSelector("#input-sort-212403 option"));
       for (var sort:sortOptions)
       {
           System.out.println("• "+sort.getText());
       }
        //11.  Select 'Name (A - Z)' verify — print PASS/FAIL
        String sortSelect1 = driver.findElement(By.xpath("//option[text()='Name (A - Z)']")).getAttribute("selected");
        if (sortSelect1.equals(atr)) {
            System.out.println("Passed: Option 'Name (A - Z)' selected");
        } else {
            System.out.println("Failed: Option 'Name (A - Z)' not selected");
        }

        //12. Select 'Price (Low > High)'  verify — print PASS/FAIL
        driver.findElement(By.xpath("//option[text()='Price (Low > High)']")).click();
        String sortSelect2 = driver.findElement(By.xpath("//option[text()='Price (Low > High)']")).getAttribute("selected");
        if (sortSelect2.equals(atr)) {
            System.out.println("Passed: Option 'Price (Low > High)' selected");
        } else {
            System.out.println("Failed: Option 'Price (Low > High)' not selected");
        }

        System.out.println("=== Task 1 Complete — Verified without Select class on Show and Sort By dropdowns ===");


    }


}
