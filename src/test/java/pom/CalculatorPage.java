package pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class CalculatorPage {

    //kajol

    private WebDriver driver;
    private SoftAssert softAssert;
    private WebDriverWait wait;

    // Private Variables - Declaration
    @FindBy(xpath = "//input[@id='display']")
    private WebElement displayBox;



    @FindBy(xpath = "//input[@name='add']")
    private WebElement addButton;

    @FindBy(xpath = "//input[@name='subtract']")
    private WebElement subtractButton;

    @FindBy(xpath = "//input[@name='multiply']")
    private WebElement multiplyButton;

    @FindBy(xpath = "//input[@name='divide']")
    private WebElement divideButton;

    @FindBy(xpath = "//input[@value='.']")
    private WebElement decimalButton;

    @FindBy(xpath = "//input[@value='=']")
    private WebElement equalsButton;

    @FindBy(xpath = "//input[@name='clearButton']")
    private WebElement clearButton;

    @FindBy(xpath = "//input[@id='display']")
    private WebElement result;




    //kajolllllllll



    // Public Constructor - Initialize the Variable
    public CalculatorPage(WebDriver driver) {
        this.softAssert = new SoftAssert();
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);

    }


    // Public Methods - Use of variable
    public void enterDisplayValue(String value) {
        try {
            displayBox.sendKeys(value);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }




    public String getDisplayValue() {
        try {
            return displayBox.getAttribute("value");
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }



    // Clicks any single digit (0-9) or decimal (.) dynamically
    public void clickDigit(WebDriver driver, String digit) {
        try {
            WebElement numBtn = driver.findElement(By.xpath("//input[@value='" + digit + "']"));
            numBtn.click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }



    // Enters a multi-digit or decimal number automatically (e.g., "20", "2.5", "123")
    public void enterNumber(WebDriver driver, String number) {
        try {
            for (char c : number.toCharArray()) {
                clickDigit(driver, String.valueOf(c));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void verifyOperationButtonDisplay() {
        try {
            if (addButton.isDisplayed() && subtractButton.isDisplayed()
                    && multiplyButton.isDisplayed() && divideButton.isDisplayed()) {
                System.out.println("All operation buttons are displayed");
            } else {
                System.out.println("Operation buttons are not displayed");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void clickAdd() {
        try {
            addButton.click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void clickSubtract() {
        try {
            subtractButton.click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void clickMultiply() {
        try {
            multiplyButton.click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void clickDivide() {
        try {
            divideButton.click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void clickDecimal() {
        try {
            decimalButton.click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void clickEquals() {
        try {
            equalsButton.click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void clickClear() {
        try {
            clearButton.click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String result() {
        return result.getAttribute("value");
    }

    public void verifypage()
    {
        wait.until(ExpectedConditions.elementToBeClickable(addButton));
        boolean displayed= addButton.isDisplayed();
        Assert.assertEquals(displayed, true, "not displayed");
    }


    public void testcaseresult(Object actual, Object expected)
    {
        softAssert.assertEquals(actual, expected, "Test Failed: Expected " + expected + " but got " + actual);
    }

    // [ADDED] Call at the end of your test to report any soft assertion failures

    public void assertAllResults()
    {
        softAssert.assertAll();
    }

}
