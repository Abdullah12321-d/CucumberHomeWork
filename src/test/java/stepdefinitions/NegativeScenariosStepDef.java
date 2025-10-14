package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.NVSignIn;
import utilites.Driver;

import java.time.Duration;

public class NegativeScenariosStepDef {
    NVSignIn nvSignIn = new NVSignIn();
    WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(10));

    @Given("user Enter Username  {string}")
    public void user_enter_username(String usernameInput) {
        nvSignIn.enterUsername(usernameInput);
    }

    @Given("user Enter Password {string}")
    public void user_enter_password(String passwordInput) {
        nvSignIn.enterPassword(passwordInput);
    }
    @And("the user click sign in")
    public void theUserClickSignIn() throws InterruptedException {
        nvSignIn.clickSign();

    }


    @Then("assert The Error masssge {string} {string}")
    public void assertTheErrorMasssge(String username, String password) {
        JavascriptExecutor js = (JavascriptExecutor) Driver.getDriver();
        if (!username.isEmpty() && !password.isEmpty()) {
            try {
                wait.until(ExpectedConditions.alertIsPresent());
                Alert alert = Driver.getDriver().switchTo().alert();
                String alertMessage = alert.getText();
                System.out.println("Alert message: " + alertMessage);
                Assert.assertTrue("Alert message is incorrect. Expected 'Incorrect username or password'.", alertMessage.contains("Incorrect username or password"));
                alert.accept();
            } catch (NoAlertPresentException e) {
                System.out.println("No alert present. Asserting on-page error message instead.");

            }
        }
        if (username.isEmpty()) {
            String validationMessage = (String) js.executeScript("return arguments[0].validationMessage;", nvSignIn.usernameInput);
            System.out.println("Actual Username Validation Message: " + validationMessage);
            Assert.assertTrue("Username validation message is incorrect", validationMessage.contains("Please fill out this field"));
        } else if (password.isEmpty()) {
            String validationMessage = (String) js.executeScript("return arguments[0].validationMessage;", nvSignIn.passwordInput);
            System.out.println("Actual Password Validation Message: " + validationMessage);
            Assert.assertTrue("Password validation message is incorrect", validationMessage.contains("Please fill out this field"));
        }
    }
}