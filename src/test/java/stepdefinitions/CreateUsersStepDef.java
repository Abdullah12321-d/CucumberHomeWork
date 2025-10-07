package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilites.Driver;

public class CreateUsersStepDef {


    @Given("the user is on the awesomeqa web")
    public void the_user_is_on_the_awesomeqa_web() {
        Driver.getDriver().get("https://awesomeqa.com/ui/index.php?route=common/home");

    }

    @Given("the user is Navigating to the Register Account page")
    public void the_user_is_navigating_to_the_register_account_page() {

    }

    @When("the user entar valid data")
    public void the_user_entar_valid_data() {

    }

    @Then("the user is Navigating to Success page")
    public void the_user_is_navigating_to_success_page() {

    }

}
