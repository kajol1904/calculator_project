package calculator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Tc_6ClearFunctionality {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.theonlinecalculator.com/");
        Thread.sleep(2000);

        WebElement SearchBox = driver.findElement(By.xpath("//input[@id='display']"));
        SearchBox.sendKeys("123");
        Thread.sleep(2000);

        WebElement Clear = driver.findElement(By.xpath("//input[@name='clearButton']"));
        Clear.click();
        Thread.sleep(2000);

        WebElement result = driver.findElement(By.xpath("//input[@id='display']"));
        System.out.println(result.getText());
        Thread.sleep(2000);

        driver.quit();

    }
}
