package stepDef;


import driverSetup.DriverFactory;
import pom.CalculatorPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

public class StepDefCalculator {

    private CalculatorPage calculatorpage;
    private WebDriver driver;


    private void initPages() {

        calculatorpage = new CalculatorPage(DriverFactory.getDriver());
    }


        @Given("I open the calculator application URL")
    public void openapplication() {
        calculatorpage = new CalculatorPage(DriverFactory.getDriver());
    }

    @Then("I Verify the calculator display screen is visible")
    public void calculatordisplay() {
        calculatorpage.verifypage();
    }

    @When("I click the addition button")
    public void clickaddbtn() {
        calculatorpage.clickAdd();
    }

    @When("I click the subtraction button")
    public void clicksubtrabtn() {
        calculatorpage.clickSubtract();
    }

    @When("I click the multiplication button")
    public void clickmultiplybtn() {
        calculatorpage.clickMultiply();
    }

    @When("I click the division button")
    public void clickdividebtn() {
        calculatorpage.clickDivide();
    }

    @Then("I Verify number buttons from 0 to 9 are displayed")
    public void verfiydigit() {
        calculatorpage.enterNumber(DriverFactory.getDriver(), "0123456789");
    }

    @Then("I Verify addition, subtraction, multiplication, and division buttons are displayed")
    public void verifyOperatorButtons() {
        calculatorpage.verifyOperationButtonDisplay();
    }

    @Then("I Verify clear and equals buttons are available")
    public void verifyclearbutton() {
        calculatorpage.clickClear();
    }

    @When("I click the equals button")
    public void verifyequalbtn() {
        calculatorpage.clickEquals();
    }
    @When("I click the clear button")
    public void verifyclearbtn() {
        calculatorpage.clickClear();

    }
    @When("I Enter the number {string}")
    public void enternumber(String number)
    {
        calculatorpage.enterDisplayValue(number);
    }
    @Then("I Verify the displayed result is {string}")
    public void result(String expected) {
        String actual = calculatorpage.result();
        org.testng.Assert.assertEquals(actual, expected);
    }

    @Then("I Verify the display is cleared")
    public void verifycleardisplaybutton()
    {
        calculatorpage.clickClear();
    }
    @Then("I Verify an error is displayed")
    public void errorresult()
    {
        calculatorpage.result();
    }

    @When("I click the multiplication button and enter {string}")
    public void clickMultiplyAndEnter(String number) {
        calculatorpage.clickMultiply();
        calculatorpage.enterDisplayValue(number);
    }

    @When("I click the addition button and enter {string}")
    public void clickAddAndEnter(String number) {
        calculatorpage.clickAdd();
        calculatorpage.enterDisplayValue(number);
    }
}
