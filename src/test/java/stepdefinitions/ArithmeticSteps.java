package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import calculator.Calculator;

public class ArithmeticSteps {

    Calculator calculator;
    int num1 = 5;
    int num2 = 18;
    int result;

    @Given("I have calculator")
    public void i_have_calculator() {
        calculator = new Calculator();
    }

    @When("I add num1 and num2 on my calculator")
    public void i_add_num1_and_num2_on_my_calculator() {
        calculator.add (num1, num2);
        result = calculator.getResult();
    }

    @Then("the result should be {int}")
    public void the_result_should_be_expectedResult(int expectedResult) {
        Assert.assertEquals(expectedResult, result);
    }

    @When("I subtract num1 and num2")
    public void i_subtract_num1_and_num2() {

        calculator.subtract(num1, num2);
        result = calculator.getResult();
    }

    @Then("the result should be a negative number")
    public void the_result_should_be_a_negative_number() {
        Assert.assertTrue("Result should be negative", result < 0);
    }

    @When("I divide num1 and num2")
    public void i_divide_num1_and_num2() {
        try {
            calculator.divide(num1, num2);
            result = calculator.getResult();
        } catch (ArithmeticException e) {
            result = Integer.MIN_VALUE;
        }
    }

    @Then("the result should be error")
    public void the_result_should_be_error() {
        try {
            calculator.divide(10, 0);
            Assert.fail("Expected an ArithmeticException for division by zero");
        } catch (ArithmeticException e) {
            Assert.assertTrue(e.getMessage().contains("/ by zero"));
        }
    }
}