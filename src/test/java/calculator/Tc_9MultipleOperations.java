package calculator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Tc_9MultipleOperations {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.theonlinecalculator.com/");
        Thread.sleep(2000);

//        WebElement SearchBox = driver.findElement(By.xpath("//input[@id='display']"));
//        SearchBox.sendKeys("value");
//
//        WebElement Number = driver.findElement(By.xpath("//input[@value='1']"));
//        Number.click();
//        WebElement Number2 = driver.findElement(By.xpath("//input[@value='0']"));
//        Number2.click();
//        Thread.sleep(2000);
//
//        WebElement Add = driver.findElement(By.xpath("//input[@name='add']"));
//        Add.click();
//        Thread.sleep(2000);
//
//        WebElement Numberr = driver.findElement(By.xpath("//input[@value='5']"));
//        Numberr.click();
//        WebElement Multi = driver.findElement(By.xpath("//input[@name='multiply']"));
//        Multi.click();
//        WebElement Numberr2 = driver.findElement(By.xpath("//input[@value='2']"));
//        Numberr2.click();
//        Thread.sleep(2000);
//
//        WebElement equalTo = driver.findElement(By.xpath("//input[@value='=']"));
//        equalTo.click();
//        Thread.sleep(2000);

        WebElement Numberr = driver.findElement(By.xpath("//input[@value='5']"));
        Numberr.click();
        WebElement Multi = driver.findElement(By.xpath("//input[@name='multiply']"));
        Multi.click();
        WebElement Numberr2 = driver.findElement(By.xpath("//input[@value='2']"));
        Numberr2.click();
        Thread.sleep(2000);

        WebElement Add = driver.findElement(By.xpath("//input[@name='add']"));
        Add.click();
        Thread.sleep(2000);

        WebElement Number = driver.findElement(By.xpath("//input[@value='1']"));
        Number.click();
        WebElement Number2 = driver.findElement(By.xpath("//input[@value='0']"));
        Number2.click();
        Thread.sleep(2000);

        WebElement equalTo = driver.findElement(By.xpath("//input[@value='=']"));
        equalTo.click();
        Thread.sleep(2000);

        WebElement result = driver.findElement(By.xpath("//input[@id='display']"));
        System.out.println(result.getText());
        Thread.sleep(2000);

        driver.quit();
    }
}
