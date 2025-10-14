package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.AWHomePage;
import pages.AWRegisterPage;
import pages.AWSuccessPage;
import utilites.ConfigReader;
import utilites.Driver;

public class CreateUsersStepDef {

     AWHomePage AWHomePage;
     AWRegisterPage AWRegisterPage;
    @Given("the user is on the awesomeqa web")
    public void the_user_is_on_the_awesomeqa_web() {
        Driver.getDriver().get(ConfigReader.getProperty("aw_url"));

    }

    @Given("the user is Navigating to the Register Account page")
    public void the_user_is_navigating_to_the_register_account_page() throws InterruptedException {
        AWHomePage AWHomePage = new AWHomePage();
        AWHomePage.myAccount();
        AWHomePage.register();

    }

    @When("the user enter valid data")
    public void the_user_enter_valid_data() throws InterruptedException {
        AWRegisterPage AWRegisterPage = new AWRegisterPage();
        AWRegisterPage.enterfirstname("Abdullah");
        AWRegisterPage.enterlastname("Abdullah");
        AWRegisterPage.enteremail(ConfigReader.getProperty("aw_email"));
        AWRegisterPage.entertelephone("6315774");
        AWRegisterPage.enterpassword(ConfigReader.getProperty("aw_Password"));
        AWRegisterPage.passworConfirm(ConfigReader.getProperty("aw_Password"));
        AWRegisterPage.checkbox();



    }

    @Then("the user is Navigating to Success page")
    public void the_user_is_navigating_to_success_page() throws InterruptedException {
        AWRegisterPage AWRegisterPage = new AWRegisterPage();
        AWSuccessPage AWSuccessPage = new AWSuccessPage();
        AWRegisterPage.submit();
        AWSuccessPage.assrtsuccess();


    }

}
